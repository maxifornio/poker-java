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
public class SinFigura extends Figura {

    public SinFigura(String nombre) {
        super(nombre);
    }

    @Override
    public boolean TieneUnaFigura() {
        super.setCartasQueFormanLaFigura(super.getCartasDeLaFigura());
        super.setValor(200 + super.CalcularValorExtraPorNumeroMasPalo(super.getCartasQueFormanLaFigura()));
        return true;
    }
    
    /*@Override
    protected int CalcularValorExtraPorNumeroMasPalo(ArrayList<Carta> cartasQueFormanLaFigura) {
        int ValorExtra = 0;
        Carta MejorCarta = super.CartaMasAltaDeLaFigura(cartasQueFormanLaFigura);
        int ValorPorPalo = super.ValorPorPaloDeFigura(MejorCarta);
        ValorExtra += MejorCarta.getValor() + ValorPorPalo;
        return ValorExtra;
    }*/

    @Override
    public Figura CrearNueva() {
        return new SinFigura("SIN FIGURA");
    }
    
}
