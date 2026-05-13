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
public abstract class Figura {

    /*
    POKER = 1000
    ESCALERA = 800
    PIERNA = 600
    PAR = 400
    SINFIGRA = 200
     */
    private ArrayList<Carta> CartasDeLaFigura; // TODAS LAS CARTAS DE LA FIGURA OSEA LAS 5
    private ArrayList<Carta> CartasQueFormanLaFigura; // LAS CARTAS QUE FORMAN LA FIGURA, EJ LAS 4 CARTAS DEL POKER
    private int valor;
    private String Nombre;

    public Figura(String nombre) {
        this.Nombre = nombre;
    }

    public ArrayList<Carta> getCartasDeLaFigura() {
        return CartasDeLaFigura;
    }

    public void setCartasDeLaFigura(ArrayList<Carta> CartasDeLaFigura) {
        this.CartasDeLaFigura = CartasDeLaFigura;
    }

    public ArrayList<Carta> getCartasQueFormanLaFigura() {
        return CartasQueFormanLaFigura;
    }

    public void setCartasQueFormanLaFigura(ArrayList<Carta> CartasQueFormanLaFigura) {
        this.CartasQueFormanLaFigura = CartasQueFormanLaFigura;
    }

    public int getValor() {
        return valor;
    }

    public void setValor(int valor) {
        this.valor = valor;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public Carta CartaMasAltaDeLaFigura(ArrayList<Carta> cartasQueFormanLaFigura) {
        Carta MasAlta = null;
        for (Carta c : cartasQueFormanLaFigura) {
            if (MasAlta == null) {
                MasAlta = c;
            } else {
                if (MasAlta.compareTo(c) < 0) {
                    MasAlta = c;
                }
            }
        }
        return MasAlta;
    }

    public int ValorPorPaloDeFigura(Carta c) {
        int ValorPorPalo = 0;
        switch (c.getPalo().getPalo()) {
            case "C" -> {
                ValorPorPalo = 10;
                break;
            }

            case "D" -> {
                ValorPorPalo = 8;
                break;
            }

            case "T" -> {
                ValorPorPalo = 6;
                break;
            }

            case "P" -> {
                ValorPorPalo = 4;
                break;
            }
        }
        return ValorPorPalo;
    }

    public int CalcularValorExtraPorNumeroMasPalo(ArrayList<Carta> cartasQueFormanLaFigura) {
        int valorExtra = 0;
        Carta mejorCarta = this.CartaMasAltaDeLaFigura(cartasQueFormanLaFigura);
        int valorPorPalo = this.ValorPorPaloDeFigura(mejorCarta);
        valorExtra += mejorCarta.getValor() + valorPorPalo;
        return valorExtra;
    }

    public abstract boolean TieneUnaFigura();
    public abstract Figura CrearNueva(); //CADA FIGURA RETORNA UNA INSTANCIA DE SI MISMA

    //protected abstract int CalcularValorExtraPorNumeroMasPalo(ArrayList<Carta> cartasQueFormanLaFigura);
}

/*
RESPALDO METODO FIGURA:
protected int CalcularValorExtraPorNumeroMasPalo (ArrayList<Carta> cartasQueFormanLaFigura, String NombreFigura) {
        int ValorExtra = 0;
        switch (NombreFigura) {
            case "POKER", "PIERNA", "PAR" -> {
                int numeroCarta = cartasQueFormanLaFigura.get(0).getValor();
                int ValorPorPalo = this.ValorPorPaloDeFigura(cartasQueFormanLaFigura.get(0));
                ValorExtra += numeroCarta + ValorPorPalo;
            }

            case "ESCALERA", "SIN FIGURA" -> {
                Carta MejorCarta = this.CartaMasAltaDeLaFigura(cartasQueFormanLaFigura);
                int ValorPorPalo = this.ValorPorPaloDeFigura(MejorCarta);
                ValorExtra += MejorCarta.getValor() + ValorPorPalo;
            }
        }
        return ValorExtra;
    }
 */
