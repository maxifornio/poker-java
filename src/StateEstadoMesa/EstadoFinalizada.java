/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package StateEstadoMesa;

import Exceptions.PokerException;
import HerenciaUsuario.Jugador;

/**
 *
 * @author camac
 */
public class EstadoFinalizada extends EstadoMesa {

    public EstadoFinalizada(MesaDeJuego Mesa/*, MesaDeJuego.Estados Estado*/) {
        super(Mesa/*, Estado*/);
    }

    @Override
    public void IngresaJugador(Jugador j) throws PokerException {
        throw new PokerException("La mesa ya finalizo.");
    }

    @Override
    public String GetNombreEstadoDeLaMesa() {
        return "Finalizada";
    }

    @Override
    public void cambiarEstado(MesaDeJuego mesa, EstadoMesa nuevoEstado) throws PokerException {
        throw new PokerException("Una vez finalizada la mesa no puede volverse a iniciar ni abrir.");
    }

}
