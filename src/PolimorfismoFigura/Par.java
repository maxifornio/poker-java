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
public class Par extends Figura {

    public Par(String nombre) {
        super(nombre);
    }

    @Override
    public boolean TieneUnaFigura() {
        boolean tiene = false;
        ArrayList<Carta> Iguales = new ArrayList<>();

        // Verificar todos los pares posibles
        for (int i = 0; i < super.getCartasDeLaFigura().size(); i++) {
            Carta Actual = super.getCartasDeLaFigura().get(i);

            for (int j = i + 1; j < super.getCartasDeLaFigura().size(); j++) {
                Carta siguiente = super.getCartasDeLaFigura().get(j);

                // Comparación por número
                if (Actual.getValor() == siguiente.getValor()) {
                    Iguales.add(Actual);
                    Iguales.add(siguiente);
                    tiene = true;
                    break; // Encontramos un par, podemos salir del bucle interno
                }
            }

            // Si ya encontramos un par, podemos terminar el proceso
            if (tiene) {
                break;
            }
        }

        // Si encontramos un par, actualizamos los valores
        if (tiene) {
            super.setCartasQueFormanLaFigura(Iguales);
            super.setValor(400 + super.CalcularValorExtraPorNumeroMasPalo(super.getCartasQueFormanLaFigura()));
        }

        return tiene;
    }

    @Override
    public Figura CrearNueva() {
        return new Par("Par");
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
