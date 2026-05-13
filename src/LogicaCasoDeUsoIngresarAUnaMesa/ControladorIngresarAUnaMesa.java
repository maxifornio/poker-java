/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LogicaCasoDeUsoIngresarAUnaMesa;

import Exceptions.PokerException;
import Fachada.EventosGenerales;
import Fachada.Fachada;
import HerenciaUsuario.*;
import InterfacesAbstractasParaReusarCodigo.InterfazAbstractaParaControladores;
import LogicaCasoDeUsoJugarAlPoker.CUJugarAlPoker;
import StateEstadoMesa.MesaDeJuego;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import observador.Observable;
import observador.Observador;

/**
 *
 * @author camac
 */
public class ControladorIngresarAUnaMesa implements Observador, InterfazAbstractaParaControladores {

    private VistaCasoDeUsoIngresarAUnaMesa vista;
    private Usuario jugador;
    private MesaDeJuego mesa; //DEBERIA OBSERVAR A LA MESA

    public ControladorIngresarAUnaMesa(VistaCasoDeUsoIngresarAUnaMesa vista, Usuario jugador) {
        this.vista = vista;
        this.jugador = jugador;
        Fachada.getInstancia().agregarObservador(this);
        this.inicializarVista();
    }

    @Override
    public void actualizar(Object evento, Observable origen) {
        if (evento.equals(EventosGenerales.MESA_CREADA) || evento.equals(EventosGenerales.MESA_LISTA_PARA_INICIAR_JUEGO) || evento.equals(EventosGenerales.MESA_FINALIZADA)) {
            this.CargarMesasAbiertas();
        }
    }

    @Override
    public void inicializarVista() {
        this.vista.MostrarNombreCompletoDelJugador(this.jugador.getNombreCompleto());
        Jugador j = (Jugador) this.jugador; //ESTO ES LEGAL? ASUMO QUE SI YA QUE YO SE QUE LO QUE VIENE ES UN JUGADOR
        this.vista.MostrarSaldoActualDelJugador(j.getSaldo());
        this.CargarMesasAbiertas();
    }

    @Override
    public void EjecutarSiguienteCasoDeUso() {
        new CUJugarAlPoker(this.jugador, this.mesa).setVisible(true);
        this.RevisarMesa();
    }

    @Override
    public void Salir() {
        this.jugador.setYaInicioSesion(false);
        this.vista.CerrarVista();
    }

    @Override
    public void MostrarError(String mensaje) {
        this.vista.mostrarError(mensaje);
    }

    public void Ingresar(int index) throws PokerException {
        if (index == -1) {
            throw new PokerException("Debe seleccionar una mesa");
        } else {
            try {
                MesaDeJuego mesaDeJuego = Fachada.getInstancia().getMesasAbiertas().get(index);
                mesaDeJuego.IngresarALaMesa((Jugador) this.jugador);
                this.mesa = mesaDeJuego;
                this.mesa.agregarObservador(this);
                this.EjecutarSiguienteCasoDeUso();
                this.vista.CerrarVista();
            } catch (PokerException ex) {
                this.MostrarError(ex.getMessage());
            }
        }
    }

    private void CargarMesasAbiertas() {
        this.LimpiarListaDeMesasAbiertas();
        this.vista.MostrarMesasAbiertas(this.MostrarMesas());
    }
    
    private void LimpiarListaDeMesasAbiertas () {
        this.vista.LimpiarListaDeMesasAbiertas(new ArrayList());
    }

    private ArrayList<String> MostrarMesas() {
        ArrayList<String> mesasTexto = new ArrayList();
        for (MesaDeJuego m : Fachada.getInstancia().getMesasAbiertas()) {
            mesasTexto.add("Mesa Nro:" + " " + m.getNumeroDeLaMesa() + "Cantidad De Jugadores Requeridos: "
                    + m.getCantidadMinimaDeJugadores() + " " + "Valor De La Apuesta Base: " + m.getApuestaBase() + " "
                    + "Cantidad Actual De Jugadores: " + m.getJugadores().size() + " " + "Nro Actual De Mano:" + m.getNumeroManoActual() + " "
                    + "Monto Total Apostado: " + m.CalcularTotalApostadoEnLaMesa() + " " + "Porcentaje De Comision: " + m.getPorcentajeDeComision() + " "
                    + "Monto Total Recaudado: " + m.CalcularGananciaTotal() + " " + "Estado De La Mesa: " + m.getEstado().GetNombreEstadoDeLaMesa());
        }
        return mesasTexto;
    }

    private void RevisarMesa() {
        try {
            this.mesa.RevisarEstadoDeLaMesa();
        } catch (PokerException ex) {
            this.vista.mostrarError(ex.getMessage());
        }
    }

}
