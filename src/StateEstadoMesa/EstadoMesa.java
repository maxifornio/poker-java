/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package StateEstadoMesa;

import Exceptions.PokerException;
import HerenciaUsuario.*;
import LogicaPoker.*;

/**
 *
 * @author camac
 */
public abstract class EstadoMesa {

    private MesaDeJuego Mesa;

    //SE DEFINE EN LA MESA UN ENUM DE ESTADOS Y CON ESO SOLUCIONO LO DEL IF
    private MesaDeJuego.Estados Estado;

    public EstadoMesa(MesaDeJuego Mesa/*, MesaDeJuego.Estados Estado*/) {
        this.Mesa = Mesa;
        /*this.Estado = Estado;*/
    }

    public MesaDeJuego getMesa() {
        return Mesa;
    }

    public MesaDeJuego.Estados getEstado() {
        return Estado;
    }

    public abstract void IngresaJugador(Jugador j) throws PokerException;

    public abstract String GetNombreEstadoDeLaMesa();

    public abstract void cambiarEstado(MesaDeJuego mesa, EstadoMesa nuevoEstado) throws PokerException;

}
