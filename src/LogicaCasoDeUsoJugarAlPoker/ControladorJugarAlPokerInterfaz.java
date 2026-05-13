/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LogicaCasoDeUsoJugarAlPoker;

import Exceptions.PokerException;
import Fachada.EventosGenerales;
import Fachada.Fachada;
import HerenciaUsuario.Jugador;
import HerenciaUsuario.Usuario;
import InterfacesAbstractasParaReusarCodigo.InterfazAbstractaParaControladores;
import LogicaCasoDeUsoIngresarAUnaMesa.CUIngresarAUnaMesa;
import LogicaPoker.Carta;
import LogicaPoker.Situacion;
import PolimorfismoFigura.Figura;
import StateEstadoMano.EstadoTerminada;
import StateEstadoMesa.MesaDeJuego;
import java.util.ArrayList;
import observador.Observable;
import observador.Observador;
import panelCartasPoker.CartaPoker;

/**
 *
 * @author camac
 */
public class ControladorJugarAlPokerInterfaz implements Observador, InterfazAbstractaParaControladores {

    private Usuario jugador;
    private MesaDeJuego mesa;
    private VistaJugarAlPoker vista;
    private boolean EstaIniciada; //ME AHORRO ABRIR INTERFACES AL PEDO

    public ControladorJugarAlPokerInterfaz(Usuario jugador, MesaDeJuego mesa, VistaJugarAlPoker v) {
        this.vista = v;
        this.jugador = jugador;
        this.mesa = mesa;
        this.mesa.agregarObservador(this);
        this.mesa.getActual().agregarObservador(this);
        this.inicializarVista();
    }

    @Override
    public void actualizar(Object evento, Observable origen) {
        if (evento.equals(EventosGenerales.JUGADOR_CAMBIO_DE_SITUACION)) {
            this.MostrarRivalesDelJugador();
            this.RevisarSituacionDeJugadores();
        }

        if (evento.equals(EventosGenerales.JUGADOR_SALIO_MESA)) {
            this.MostrarRivalesDelJugador();
        }

        if (evento.equals(EventosGenerales.AUMENTA_EL_POZO)) {
            this.vista.MostrarValorActualDelPozo(this.mesa.getActual().getPozo().getValor());
        }

        if (evento.equals(EventosGenerales.JUGADOR_INICIO_UNA_APUESTA) || evento.equals(EventosGenerales.SE_PAGO_APUESTA)) {
            this.ActualizarDatos();
        }

        if (evento.equals(EventosGenerales.NADIE_INICIO_APUESTA)) {
            this.MostrarEstadoDeLaMano();
        }

        if (evento.equals(EventosGenerales.TODOS_PASARON)) {
            this.MostrarNombreJugadorGanador();
            this.ActualizarDatos();
        }

        if (evento.equals(EventosGenerales.MANO_PIDIENDO_CARTAS)) {
            this.MostrarEstadoDeLaMano();
        }

        if (evento.equals(Situacion.PIDIO_CARTAS)) {
            this.MostrarNombreMejorFiguraDelJugador((Jugador) this.jugador);
        }

        if (evento.equals(EventosGenerales.TODOS_PIDIERON_CARTAS)) {
            this.MostrarNombreJugadorGanador();
            this.ActualizarDatos();
            this.MostrarCartas();
            this.MostrarTextoDeGananciaAlJugadorGanador();
        }

        if (evento.equals(EventosGenerales.FINALIZO_MANO)) {
            this.MostrarNombreJugadorGanador();
            this.ActualizarDatos();
        }

        if (evento.equals(EventosGenerales.SE_SETEO_NUEVA_MANO)) {
            if (!this.EstaIniciada) {
                this.vista.CerrarVista();
                this.IniciarInterfaz();
                this.vista.MostrarValorActualDelPozo(this.mesa.getActual().getPozo().getValor());
                this.EstaIniciada = true;
            }
        }
    }

    @Override
    public void inicializarVista() {
        Jugador j = (Jugador) this.jugador;
        this.MostrarLasFigurasDelSistema();
        this.MostrarRivalesDelJugador();
        this.MostrarCartas();
        this.MostrarNombreMejorFiguraDelJugador(j);
        this.vista.MostrarNumeroDeLaMesa(this.mesa.getNumeroDeLaMesa());
        this.vista.MostrarNombreDelJugador(this.jugador.getNombreCompleto());
        this.vista.MostrarSaldoDelJugador(j.getSaldo());
        this.vista.MostrarNumeroDeLaManoActual(this.mesa.getActual().getNumeroDeMano());
        this.vista.MostrarValorActualDelPozo(this.mesa.getActual().getPozo().getValor());
        this.MostrarEstadoDeLaMano();
        this.vista.MostrarApuestaActual(0);
    }

    @Override
    public void EjecutarSiguienteCasoDeUso() {
        new CUIngresarAUnaMesa(this.jugador).setVisible(true);
        this.vista.CerrarVista();
    }

    @Override
    public void Salir() {
        this.mesa.EliminarJugador((Jugador) this.jugador);
        this.vista.CerrarVista();
    }

    @Override
    public void MostrarError(String mensaje) {
        this.vista.mostrarError(mensaje);
    }

    private ArrayList<String> MostrarRivales() {
        ArrayList<String> rivalesTexto = new ArrayList<>();
        ArrayList<Jugador> jugadoresSINELQUEVEELPANEL = new ArrayList<>(this.mesa.getJugadores());
        for (Jugador j : jugadoresSINELQUEVEELPANEL) {
            String situacionJugador = j.getSituacion().toString();
            rivalesTexto.add(j.getNombreCompleto() + " " + situacionJugador);
        }
        return rivalesTexto;
    }

    private ArrayList<String> MostrarFigurasDelSistema() {
        ArrayList<String> figuras = new ArrayList();
        for (Figura f : Fachada.getInstancia().getFiguras()) {
            figuras.add(f.getNombre());
        }
        return figuras;
    }

    private void MostrarLasFigurasDelSistema() {
        this.vista.MostrarListaDeFigurasDelSistema(this.MostrarFigurasDelSistema());
    }

    private void MostrarRivalesDelJugador() {
        this.vista.MostrarListaDeRivales(this.MostrarRivales());
    }

    private ArrayList<CartaPoker> AdaptarCartasDelJugador() {
        ArrayList<CartaAddapter> cartasAdaptadas = new ArrayList();
        Jugador j = (Jugador) this.jugador;
        for (Carta c : j.getCartasDeLaMano()) {
            cartasAdaptadas.add(new CartaAddapter(c));
        }
        ArrayList<CartaPoker> cartasPoker = new ArrayList(cartasAdaptadas);
        j.setCartasDeLaManoAdaptadas(cartasAdaptadas);
        return cartasPoker;
    }

    public void NoIniciarApuesta() {
        try {
            this.mesa.getActual().NoIniciarApuesta((Jugador) this.jugador);
            if (this.mesa.NadieDeseaIniciarApuesta()) {
                this.mesa.getActual().CrearNuevaMano(this.mesa.getActual().getPozo().getValor());
            }
        } catch (PokerException ex) {
            this.vista.mostrarError(ex.getMessage());
        }
    }

    public void IniciarApuesta(int monto) {
        try {
            this.mesa.getActual().IniciarUnaApuesta((Jugador) this.jugador, monto);
        } catch (PokerException ex) {
            this.vista.mostrarError(ex.getMessage());
        }
    }

    private void MostrarEstadoDeLaMano() {
        this.vista.MostrarEstadoActualDeLaMano(this.mesa.getActual().getEstado().GetNombreEstadoDeLaMano());
    }

    public void PagarApuesta() {
        try {
            this.mesa.getActual().PagarApuesta((Jugador) this.jugador, this.mesa.getActual().getApuesta().getValor());
        } catch (PokerException ex) {
            this.vista.mostrarError(ex.getMessage());
        }
    }

    public void Pasar() {
        try {
            this.mesa.getActual().Pasar((Jugador) this.jugador);
        } catch (PokerException ex) {
            this.vista.mostrarError(ex.getMessage());
        }
    }

    private void ActualizarDatos() {
        Jugador j = (Jugador) this.jugador;
        this.vista.MostrarApuestaActual(this.mesa.getActual().getApuesta().getValor());
        this.MostrarEstadoDeLaMano();
        this.vista.MostrarValorActualDelPozo(this.mesa.getActual().getPozo().getValor());
        this.vista.MostrarSaldoDelJugador(j.getSaldo());
    }

    private void RevisarSituacionDeJugadores() {
        try {
            this.mesa.getActual().EvaluarSituacionDeLosJugadores();
        } catch (PokerException ex) {
            this.vista.mostrarError(ex.getMessage());
        }
    }

    private void MostrarNombreJugadorGanador() {
        this.vista.MostrarNombreDelJugadorGanador("El jugador ganador de la mano es: " + this.mesa.getActual().getGanador().getJugador().getNombreCompleto() + " Con la figura: " + this.mesa.getActual().getGanador().getFigura().getNombre() + ".");
    }

    public void PedirNuevasCartas() {
        Jugador j = (Jugador) this.jugador;
        try {
            this.mesa.getActual().PedirCartas(j, this.ObtenerCantidadDeCartasQuePidioElJugador());
            this.MostrarTextoDePedidaDeCartas(j.getCantiCartasPedidas());
        } catch (PokerException ex) {
            this.vista.mostrarError(ex.getMessage());
        }
    }

    private int ObtenerCantidadDeCartasQuePidioElJugador() {
        int cant = 0;
        ArrayList<CartaAddapter> cartas = new ArrayList();
        Jugador j = (Jugador) this.jugador;
        for (CartaAddapter c : j.getCartasDeLaManoAdaptadas()) {
            if (!c.estaVisible()) {
                cant++;
                cartas.add(c);
            }
        }
        j.DescartarCartas(cartas);
        j.setCantiCartasPedidas(cant);
        return cant;
    }

    private void MostrarNombreMejorFiguraDelJugador(Jugador j) {
        this.vista.MostrarNombreFiguraMasAltaDelJugador(this.mesa.getActual().getNombreMejorFiguraDelJugador(j));
    }

    private void MostrarCartas() {
        this.vista.MostrarListaDeCartasDelJugador(this.AdaptarCartasDelJugador());
    }

    private void MostrarTextoDePedidaDeCartas(int cant) {
        this.vista.MostrarTextoDePedidaDeCartas("Pediste: " + cant + " cartas nuevas.");
    }

    private void MostrarTextoDeGananciaAlJugadorGanador() {
        Jugador j = (Jugador) this.jugador;
        Jugador Ganador = this.mesa.getActual().getGanador().getJugador();
        if (j.equals(Ganador)) {
            int ganancia = this.mesa.getActual().CalcularGanancia();
            this.vista.MostrarMensajeDeGananciaAlJugadorGanador("Ganaste: $" + ganancia + ".");
        }
    }

    public void SeguirJugando() {
        if (this.mesa.getActual().getEstado() instanceof EstadoTerminada) {
            try {
                Jugador j = (Jugador) this.jugador;
                this.mesa.PuedeSeguirJugando(j);
                if (this.mesa.getJugadores().size() == 1) {
                    this.GanoJugador();
                }
                if (this.mesa.getJugadores().size() > 1 && this.mesa.TodosQuierenSeguirJugando()) {
                    this.mesa.getActual().CrearNuevaMano(0);
                }
            } catch (PokerException ex) {
                this.vista.mostrarError(ex.getMessage());
                this.EjecutarSiguienteCasoDeUso();
            }
        } else {
            this.vista.mostrarError("Debe terminar la mano para decidir si sigue jugando o no");
        }
    }

    public void AbandonarMesa() {
        if (this.mesa.getActual().getEstado() instanceof EstadoTerminada) {
            if (this.mesa.getJugadores().size() >= 2) {
                this.mesa.EliminarJugador((Jugador) this.jugador);
                this.EjecutarSiguienteCasoDeUso();
            }
        } else {
            this.vista.mostrarError("Debe terminar la mano para decidir si sigue jugando o no");
        }
    }

    private void GanoJugador() {
        this.vista.MostrarGanaste("Ganaste, eres el ultimo jugador en la mesa!");
        try {
            this.mesa.FinalizarMesa();
        } catch (PokerException ex) {
            this.vista.mostrarError(ex.getMessage());
        }
        this.EjecutarSiguienteCasoDeUso();
    }

    private void IniciarInterfaz() {
        if (this.mesa.JugadorSigueEnLaMesa((Jugador) this.jugador)) {
            new JugarAlPoker(this.jugador, this.mesa).setVisible(true);
        }
    }

}
