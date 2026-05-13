/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package StateEstadoMano;

import Exceptions.PokerException;
import HerenciaUsuario.*;

/**
 *
 * @author camac
 */
public abstract class EstadoMano {
    
    private Mano Mano;

    public EstadoMano(Mano Mano) {
        this.Mano = Mano;
    }

    public Mano getMano() {
        return Mano;
    }

    public void setMano(Mano Mano) {
        this.Mano = Mano;
    }
    
    public abstract void IniciarApuesta (Jugador j, int monto) throws PokerException;
    public abstract void NoIniciarApuesta (Jugador j) throws PokerException;
    public abstract void PedirCartas (Jugador j, int cantidadDeCartas) throws PokerException;
    public abstract void PagarApuesta (Jugador j, int monto) throws PokerException;
    public abstract void Pasar (Jugador j) throws PokerException;
    public abstract String GetNombreEstadoDeLaMano();
    public abstract void CambiarEstado (Mano mano, EstadoMano estado) throws PokerException;
    
    //Cada estado hara algo segun corresponda con esos metodos.
    
}
