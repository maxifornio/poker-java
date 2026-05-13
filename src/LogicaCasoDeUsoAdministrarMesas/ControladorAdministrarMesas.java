/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LogicaCasoDeUsoAdministrarMesas;

import Exceptions.PokerException;
import Fachada.EventosGenerales;
import Fachada.Fachada;
import HerenciaUsuario.Usuario;
import StateEstadoMesa.*;
import java.util.ArrayList;
import observador.Observable;
import observador.Observador;
import InterfacesAbstractasParaReusarCodigo.InterfazAbstractaParaControladores;
import LogicaCasoDeUsoCrearMesa.CUCrearMesa;
import StateEstadoMano.Mano;

/**
 *
 * @author camac
 */
public class ControladorAdministrarMesas implements Observador, InterfazAbstractaParaControladores {

    private VistaCasoDeUsoAdministrarMesas vista; //VISTA
    private ArrayList<MesaDeJuego> mesas; //MODELO
    private Usuario administrador;

    public ControladorAdministrarMesas(VistaCasoDeUsoAdministrarMesas vista, Usuario u) {
        this.vista = vista;
        this.administrador = u;
        Fachada.getInstancia().agregarObservador(this);
    }

    @Override
    public void actualizar(Object evento, Observable origen) {
        if (evento.equals(EventosGenerales.MESA_CREADA)) {
            this.inicializarVista();
        }

        if (evento.equals(EventosGenerales.MESA_FINALIZADA)) {
            this.inicializarVista();
        }
        
        if (evento.equals(EventosGenerales.MESA_LISTA_PARA_INICIAR_JUEGO)) {
            this.inicializarVista();
        }

        if (evento.equals(EventosGenerales.FINALIZO_MANO)) {
            this.CalcularTotalRecaudado();
            this.inicializarVista();
        }
    }

    @Override
    public void inicializarVista() {
        this.CargarMesas();
        this.vista.MostrarTotalRecaudado();
        this.vista.MostrarMesas(this.MostrarMesas());
    }

    private ArrayList<String> MostrarMesas() {
        ArrayList<String> mesasTexto = new ArrayList();
        for (MesaDeJuego m : this.mesas) {
            mesasTexto.add("Mesa Nro:" + " " + m.getNumeroDeLaMesa() + "Cantidad De Jugadores Requeridos: "
                    + m.getCantidadMinimaDeJugadores() + " " + "Valor De La Apuesta Base: " + m.getApuestaBase() + " "
                    + "Cantidad Actual De Jugadores: " + m.getJugadores().size() + " " + "Nro Actual De Mano:" + m.getNumeroManoActual() + " "
                    + "Monto Total Apostado: " + m.CalcularTotalApostadoEnLaMesa() + " " + "Porcentaje De Comision: " + m.getPorcentajeDeComision() + " "
                    + "Monto Total Recaudado: " + m.CalcularGananciaTotal() + " " + "Estado De La Mesa: " + m.getEstado().GetNombreEstadoDeLaMesa());
        }
        return mesasTexto;
    }

    public int CalcularTotalRecaudado() {
        int total = 0;
        if (this.mesas != null) {
            for (MesaDeJuego mesa : this.mesas) {
                total += mesa.CalcularGananciaTotal();
            }
        }
        return total;
    }

    public void MostrarDetalleDeLaMesa(int index) throws PokerException {
        if (index > -1) {
            MesaDeJuego mesaDeJuego = this.mesas.get(index);
            if (mesaDeJuego != null) {
                this.vista.MostrarDetalleMesa(this.MostrarDetalleManos(mesaDeJuego.getTodasLasManos()));
            }
        } else {
            this.vista.mostrarError("Debe seleccionar una mesa para poder ver el detalle.");
        }
    }

    private ArrayList<String> MostrarDetalleManos(ArrayList<Mano> todasLasManos) {
        ArrayList<String> manosTexto = new ArrayList();
        for (Mano m : todasLasManos) {
            manosTexto.add("Mano Nro: " + m.getNumeroMano() + " Cant Jugadores: " + m.getJugadoresDeLaMano().size() + " Total Apostado: " + m.getPozo().getValor()
                    + " Estado De La Mano: " + m.getEstado().GetNombreEstadoDeLaMano()
                    + " Nombre Del Jugador Ganador: " + m.getGanador().getJugador().getNombreCompleto()
                    + " Nombre De La Figura Con La Que Gano: " + m.getGanador().getFigura().getNombre());
        }
        return manosTexto;
    }

    @Override
    public void EjecutarSiguienteCasoDeUso() {
        new CUCrearMesa(/*this.administrador*/).setVisible(true);
    }

    @Override
    public void Salir() {
        this.administrador.setYaInicioSesion(false);
        this.vista.CerrarVista();
    }

    private void CargarMesas() {
        this.mesas = Fachada.getInstancia().getMesas();
        this.SuscribirseComoObservador();
    }

    private void SuscribirseComoObservador() {
        for (MesaDeJuego mesa : this.mesas) {
            mesa.quitarObservador(this);
        }

        for (MesaDeJuego mesa : this.mesas) {
            mesa.agregarObservador(this);
            for (Mano m : mesa.getTodasLasManos()) {
                m.agregarObservador(this);
            }
        }
    }

    @Override
    public void MostrarError(String mensaje) {
        this.vista.mostrarError(mensaje);
    }

}
