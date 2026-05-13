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
public class EstadoAbierta extends EstadoMesa {

    public EstadoAbierta(MesaDeJuego Mesa/*, MesaDeJuego.Estados Estado*/) {
        super(Mesa/*, Estado*/);
    }

    @Override
    public void IngresaJugador(Jugador j) throws PokerException {
        super.getMesa().IngresarUnJugador(j);
    }

    @Override
    public String GetNombreEstadoDeLaMesa() {
        return "Abierta";
    }

    @Override
    public void cambiarEstado(MesaDeJuego mesa, EstadoMesa nuevoEstado) throws PokerException {
        if (nuevoEstado instanceof EstadoAbierta) {
            throw new PokerException("La mesa ya está abierta.");
        }
        mesa.setEstadoInterno(nuevoEstado);
    }

}
