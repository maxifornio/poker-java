/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package StateEstadoMano;

import Exceptions.PokerException;
import HerenciaUsuario.Jugador;
import LogicaPoker.Situacion;

/**
 *
 * @author camac
 */
public class EstadoEsperandoApuesta extends EstadoMano {
    
    public EstadoEsperandoApuesta(StateEstadoMano.Mano Mano) {
        super(Mano);
    }

    @Override
    public String GetNombreEstadoDeLaMano() {
        return "Esperando Apuesta";
    }

    @Override
    public void IniciarApuesta(Jugador j, int monto) throws PokerException {
        super.getMano().IniciarApuesta(j, monto);
    }

    @Override
    public void PedirCartas(Jugador j, int cantidadDeCartas) throws PokerException {
        throw new PokerException ("No se puede pedir cartas, ya que no se inicio apuesta aun.");
    }

    @Override
    public void PagarApuesta(Jugador j, int monto) throws PokerException {
        throw new PokerException ("No hay apuesta iniciada.");
    }

    @Override
    public void Pasar(Jugador j) throws PokerException {
        throw new PokerException ("No se puede pasar en esta instancia de la mano.");
    }

    @Override
    public void NoIniciarApuesta(Jugador j) throws PokerException {
        super.getMano().NoIniciar(j);
    }

    @Override
    public void CambiarEstado(StateEstadoMano.Mano mano, EstadoMano estado) throws PokerException {
        if (estado instanceof EstadoEsperandoApuesta) {
            throw new PokerException("Ya se esta esperando apuesta.");
        }
        mano.setEstadoInterno(estado);
    }
    
}
