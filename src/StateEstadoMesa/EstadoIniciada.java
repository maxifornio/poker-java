/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package StateEstadoMesa;

import Exceptions.PokerException;
import Fachada.EventosGenerales;
import HerenciaUsuario.Jugador;

/**
 *
 * @author camac
 */
public class EstadoIniciada extends EstadoMesa {

    public EstadoIniciada(MesaDeJuego Mesa/*, MesaDeJuego.Estados Estado*/) {
        super(Mesa/*, Estado*/);
    }

    @Override
    public void IngresaJugador(Jugador j) throws PokerException {
        throw new PokerException("La mesa ya esta iniciada.");
    }

    @Override
    public String GetNombreEstadoDeLaMesa() {
        return "Iniciada";
    }

    @Override
    public void cambiarEstado(MesaDeJuego mesa, EstadoMesa nuevoEstado) throws PokerException {
        if (nuevoEstado instanceof EstadoIniciada || nuevoEstado instanceof EstadoAbierta) {
            throw new PokerException("Una vez iniciada la mesa no puede volverse a abrir ni volverse a iniciar.");
        }
        mesa.setEstadoInterno(nuevoEstado);
        mesa.avisar(EventosGenerales.MESA_FINALIZADA);
    }

}
