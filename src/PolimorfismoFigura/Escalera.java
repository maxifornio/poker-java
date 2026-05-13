/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PolimorfismoFigura;

import HerenciaUsuario.Jugador;
import LogicaPoker.Carta;
import java.util.ArrayList;
import java.util.Collections;

/**
 *
 * @author camac
 */
public class Escalera extends Figura {

    public Escalera(String nombre) {
        super(nombre);
    }

    @Override
    public boolean TieneUnaFigura() {
        boolean tiene = false;
        int Contador = 0;
        Carta Anterior = null; //LO USO PARA IR VIENDO LA CARTA ANTERIOR PARA IR COMPARANDO CON LA QUE VA EN EL FOR

        //ORDENO LAS CARTAS DE MENOR A MAYOR
        ArrayList<Carta> CartasOrdenadas = super.getCartasDeLaFigura(); // Crear una copia de la lista
        Collections.sort(CartasOrdenadas); // Ordenar la lista usando el compareTo

        //UNA VEZ TENGO LAS CARTAS ORDENADAS DE MENOR A MAYOR SIMPLEMENTE DEBO VER SI SON TODAS CONTINUAS
        for (Carta c : CartasOrdenadas) {
            if (Anterior == null) {
                Anterior = c;
            } else {
                if (Anterior.getValor() + 1 == c.getValor()) {
                    Contador++;
                    Anterior = c;
                } else {
                    break; //PARA NO RECORRER AL PEDO
                }
            }
        }

        //EVALUO EL RESULTADO PARA DEVOLVER SI TIENE O NO LA ESCALERA
        if (Contador == 4) {
            tiene = true;
            super.setCartasQueFormanLaFigura(CartasOrdenadas); // LAS CARTAS ORDENADAS SON LA ESCALERA
            super.setValor(800 + super.CalcularValorExtraPorNumeroMasPalo(super.getCartasQueFormanLaFigura()));
        }
        return tiene;
    }
    
    @Override
    public Figura CrearNueva() {
        return new Escalera("Escalera");
    }

    /*@Override
    protected int CalcularValorExtraPorNumeroMasPalo(ArrayList<Carta> cartasQueFormanLaFigura) {
        int ValorExtra = 0;
        Carta MejorCarta = super.CartaMasAltaDeLaFigura(cartasQueFormanLaFigura);
        int ValorPorPalo = super.ValorPorPaloDeFigura(MejorCarta);
        ValorExtra += MejorCarta.getValor() + ValorPorPalo;
        return ValorExtra;
    }*/

}
