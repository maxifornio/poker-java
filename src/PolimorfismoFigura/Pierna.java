/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PolimorfismoFigura;

import HerenciaUsuario.Jugador;
import LogicaPoker.Carta;
import java.util.ArrayList;

/**
 *
 * @author camac
 */
public class Pierna extends Figura {

    public Pierna(String nombre) {
        super(nombre);
    }

    @Override
    public boolean TieneUnaFigura() {
        boolean tiene = false;
        ArrayList<Carta> Iguales = new ArrayList<>();

        // Verificar todas las combinaciones posibles para encontrar "Trío"
        for (int i = 0; i < super.getCartasDeLaFigura().size(); i++) {
            Carta Actual = super.getCartasDeLaFigura().get(i);
            ArrayList<Carta> tempIguales = new ArrayList<>();
            tempIguales.add(Actual);

            for (int j = i + 1; j < super.getCartasDeLaFigura().size(); j++) {
                Carta siguiente = super.getCartasDeLaFigura().get(j);

                // Comparación por número
                if (Actual.getValor() == siguiente.getValor()) {
                    tempIguales.add(siguiente);
                }
            }

            // Si encontramos tres cartas iguales, actualizamos
            if (tempIguales.size() == 3) {
                Iguales = tempIguales;
                tiene = true;
                break; // Encontramos un "Trío", podemos salir del bucle
            }
        }

        // Si encontramos "Trío", actualizamos los valores
        if (tiene) {
            super.setCartasQueFormanLaFigura(Iguales);
            super.setValor(600 + super.CalcularValorExtraPorNumeroMasPalo(super.getCartasQueFormanLaFigura()));
        }

        return tiene;
    }
    
    @Override
    public Figura CrearNueva() {
        return new Pierna("Pierna");
    }

    /*@Override
    protected int CalcularValorExtraPorNumeroMasPalo(ArrayList<Carta> cartasQueFormanLaFigura) {
        int ValorExtra = 0;
        int numeroCarta = cartasQueFormanLaFigura.get(0).getValor();
        int ValorPorPalo = super.ValorPorPaloDeFigura(cartasQueFormanLaFigura.get(0));
        ValorExtra += numeroCarta + ValorPorPalo;
        return ValorExtra;
    }*/

}
