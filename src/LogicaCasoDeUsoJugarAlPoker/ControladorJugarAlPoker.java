/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LogicaCasoDeUsoJugarAlPoker;

import Fachada.EventosGenerales;
import HerenciaUsuario.*;
import InterfacesAbstractasParaReusarCodigo.InterfazAbstractaParaControladores;
import StateEstadoMesa.MesaDeJuego;
import observador.Observable;
import observador.Observador;

/**
 *
 * @author camac
 */
public class ControladorJugarAlPoker implements Observador, InterfazAbstractaParaControladores {

    private VistaCasoDeUsoJugarAlPoker vista;
    private Usuario jugador;
    private MesaDeJuego mesa;

    public ControladorJugarAlPoker(VistaCasoDeUsoJugarAlPoker vista, Usuario jug, MesaDeJuego m) {
        this.vista = vista;
        this.jugador = jug;
        this.mesa = m;
        this.mesa.agregarObservador(this);
        this.inicializarVista();
    }

    @Override
    public void actualizar(Object evento, Observable origen) {
        if (evento.equals(EventosGenerales.JUGADOR_INGRESO_MESA) || evento.equals(EventosGenerales.JUGADOR_SALIO_MESA)) {
            this.MostrarMesajeDeEspera();
        }

        if (evento.equals(EventosGenerales.MESA_LISTA_PARA_INICIAR_JUEGO)) {
            this.PonerAJugarALosJugadores();
        }
    }

    @Override
    public void inicializarVista() {
        this.vista.MostrarNombreDelJugador(this.jugador.getNombreCompleto());
        this.vista.MostranNumeroDeLaMesa(this.mesa.getNumeroDeLaMesa());
        this.MostrarMesajeDeEspera();
    }

    @Override
    public void EjecutarSiguienteCasoDeUso() {
        this.JugarAlPoker();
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

    private void MostrarMesajeDeEspera() {
        this.vista.MostrarMensajeDeEspera("Esperando inicio de juego, hay: " + this.mesa.getJugadores().size() + " Jugadores de: " + this.mesa.getCantidadMinimaDeJugadores() + " en la mesa.");
    }

    private void JugarAlPoker() {
        new JugarAlPoker((Jugador) this.jugador, this.mesa).setVisible(true);
        this.vista.CerrarVista();
    }

    private void PonerAJugarALosJugadores() {
        this.vista.IniciarJuegoDePoker();
    }

}
