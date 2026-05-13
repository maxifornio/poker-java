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
public class EstadoTerminada extends EstadoMano {
    
    public EstadoTerminada(StateEstadoMano.Mano Mano) {
        super(Mano);
    }

    @Override
    public String GetNombreEstadoDeLaMano() {
        return "Terminada";
    }

    @Override
    public void IniciarApuesta(Jugador j, int monto) throws PokerException {
        throw new PokerException ("La mano ya termino, no se puede iniciar apuestas.");
    }

    @Override
    public void PedirCartas(Jugador j, int cantidadDeCartas) throws PokerException {
        throw new PokerException ("No puede pedir cartas por que la mano uya termino.");
    }

    @Override
    public void PagarApuesta(Jugador j, int monto) throws PokerException {
        throw new PokerException ("No se puede pagar una apuesta por que la mano ya termino.");
    }

    @Override
    public void Pasar(Jugador j) throws PokerException {
        throw new PokerException ("La mano ya termino, no puede pasar.");
    }

    @Override
    public void NoIniciarApuesta(Jugador j) throws PokerException {
        throw new PokerException ("No es posible indicar que no desea iniciar una apuesta en este momento.");
    }

    @Override
    public void CambiarEstado(StateEstadoMano.Mano mano, EstadoMano estado) throws PokerException {
        if (!(mano.getEstado() instanceof EstadoTerminada)) {
            throw new PokerException ("La mano ya finalizo, no es posible cambiarle el estado ahora.");
        }
    }
    
}
