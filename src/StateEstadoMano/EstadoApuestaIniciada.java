/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package StateEstadoMano;

import Exceptions.PokerException;
import HerenciaUsuario.Jugador;

/**
 *
 * @author camac
 */
public class EstadoApuestaIniciada extends EstadoMano {

    public EstadoApuestaIniciada(StateEstadoMano.Mano Mano) {
        super(Mano);
    }

    @Override
    public String GetNombreEstadoDeLaMano() {
        return "Apuesta Iniciada";
    }

    @Override
    public void IniciarApuesta(Jugador j, int monto) throws PokerException {
        throw new PokerException("Ya hay una apuesta iniciada.");
    }

    @Override
    public void PedirCartas(Jugador j, int cantidadDeCartas) throws PokerException {
        throw new PokerException("No puede pedir cartas sin antes haber pagado la apuesta.");
    }

    @Override
    public void PagarApuesta(Jugador j, int monto) throws PokerException {
        super.getMano().PagarLaApuesta(j, monto);
    }

    @Override
    public void Pasar(Jugador j) throws PokerException {
        super.getMano().PasaJugador(j);
    }

    @Override
    public void NoIniciarApuesta(Jugador j) throws PokerException {
        throw new PokerException("No es posible indicar que no desea iniciar una apuesta en este momento.");
    }

    @Override
    public void CambiarEstado(StateEstadoMano.Mano mano, EstadoMano estado) throws PokerException {
        if (estado instanceof EstadoApuestaIniciada) {
            throw new PokerException("La apuesta ya inicio.");
        }
        mano.setEstadoInterno(estado);
    }
}
