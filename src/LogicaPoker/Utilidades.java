/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LogicaPoker;

import HerenciaUsuario.Jugador;
import PolimorfismoFigura.Figura;

/**
 *
 * @author camac
 */
public class Utilidades implements Comparable<Utilidades> { //esta seria la clase comparable y la puedo usar para ver que jugador gano y aca iria todo lo que varia del jugador y la situacion

    private Jugador jugador;
    private Figura figura;

    public Utilidades(Jugador jugador, Figura figura) {
        this.jugador = jugador;
        this.figura = figura;
    }

    public Jugador getJugador() {
        return jugador;
    }

    public Figura getFigura() {
        return figura;
    }

    @Override
    public int compareTo(Utilidades otraUtilidad) {
        // Comparamos las figuras por su valor base
        int diferenciaValor = Integer.compare(this.figura.getValor(), otraUtilidad.getFigura().getValor());

        // Si las figuras tienen el mismo valor, comparamos por la carta más alta
        if (diferenciaValor == 0) {
            Carta cartaMasAlta1 = this.figura.CartaMasAltaDeLaFigura(this.figura.getCartasDeLaFigura());
            Carta cartaMasAlta2 = otraUtilidad.getFigura().CartaMasAltaDeLaFigura(otraUtilidad.getFigura().getCartasDeLaFigura());

            // Si la carta más alta es diferente, la que tiene el valor más alto gana
            if (cartaMasAlta1.getValor() != cartaMasAlta2.getValor()) {
                return Integer.compare(cartaMasAlta1.getValor(), cartaMasAlta2.getValor());
            }

            // Si la carta más alta es igual, comparamos por el palo de la carta más alta
            int palo1 = cartaMasAlta1.getPalo().getValor();  // Asumimos que getPalo() devuelve el palo y getValor() devuelve su valor
            int palo2 = cartaMasAlta2.getPalo().getValor();

            return Integer.compare(palo1, palo2);
        }

        // Si el valor base de la figura es diferente, devolvemos la comparación
        return diferenciaValor;
    }

    /*@Override
    public int compareTo(Utilidades otraUtilidad) {
        // Comparamos las figuras de ambas instancias de Utilidades
        return Integer.compare(this.figura.getValor(), otraUtilidad.getFigura().getValor());
    }*/
}
