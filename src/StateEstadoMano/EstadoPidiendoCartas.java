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
public class EstadoPidiendoCartas extends EstadoMano {
    
    public EstadoPidiendoCartas(StateEstadoMano.Mano Mano) {
        super(Mano);
    }

    @Override
    public String GetNombreEstadoDeLaMano() {
        return "Pidiendo Cartas";
    }

    @Override
    public void IniciarApuesta(Jugador j, int monto) throws PokerException {
        throw new PokerException ("No se puede iniciar apuesta durante la peticion de cartas.");
    }

    @Override
    public void PedirCartas(Jugador j, int cantidadDeCartas) throws PokerException {
        super.getMano().PedirLasCartas(j, cantidadDeCartas);
    }

    @Override
    public void PagarApuesta(Jugador j, int monto) throws PokerException {
        throw new PokerException ("No puede pagar la apuesta mientras se piden las cartas.");
    }

    @Override
    public void Pasar(Jugador j) throws PokerException {
        throw new PokerException ("No se puede pasar en esta instancia de la mano.");
    }

    @Override
    public void NoIniciarApuesta(Jugador j) throws PokerException {
        throw new PokerException ("No es posible indicar que no desea iniciar una apuesta en este momento.");
    }

    @Override
    public void CambiarEstado(StateEstadoMano.Mano mano, EstadoMano estado) throws PokerException {
        if (estado instanceof EstadoPidiendoCartas) {
            throw new PokerException("Ya se estan pidiendo las cartas.");
        }
        mano.setEstadoInterno(estado);
    }
    
}
