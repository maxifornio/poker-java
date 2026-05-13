/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LogicaPoker;

import HerenciaUsuario.Jugador;

/**
 *
 * @author camac
 */
public class Apuesta {

    private final int Valor;
    private Jugador jugador; //JUGADOR QUE INICIO LA APUESTA

    public Apuesta(int Valor, Jugador jugador) {
        this.Valor = Valor;
        this.jugador = jugador;
    }

    public Jugador getJugador() {
        return jugador;
    }

    public void setJugador(Jugador jugador) {
        this.jugador = jugador;
    }

    public Apuesta(int Valor) {
        this.Valor = Valor;
    }

    public int getValor() {
        return Valor;
    }

}
