/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package HerenciaUsuario;

import Exceptions.PokerException;
import LogicaCasoDeUsoJugarAlPoker.CartaAddapter;
import LogicaPoker.*;
import PolimorfismoFigura.Figura;
import java.util.ArrayList;

/**
 *
 * @author camac
 */
public class Jugador extends Usuario {

    private int Saldo;
    private int CantiCartasPedidas;
    private boolean SigueJugando = false;
    private Situacion Situacion;
    private Apuesta Apuesta;
    private Figura FiguraDeLaMano;
    private ArrayList<Carta> CartasDeLaMano;
    private ArrayList<CartaAddapter> CartasDeLaManoAdaptadas;
    private int PuntajeActual; //valor de la figura que tiene en dicha mano
    //private boolean YaEstaEnUnaMesa;

    public Jugador(String Cedula, String Password, boolean esAdmin, String NombreCompleto, int saldo) {
        super(Cedula, Password, esAdmin, NombreCompleto);
        this.Saldo = saldo;
        this.Situacion = Situacion.ACCION_PENDIENTE;
    }

    public ArrayList<CartaAddapter> getCartasDeLaManoAdaptadas() {
        return CartasDeLaManoAdaptadas;
    }

    public void setCartasDeLaManoAdaptadas(ArrayList<CartaAddapter> CartasDeLaManoAdaptadas) {
        this.CartasDeLaManoAdaptadas = new ArrayList();
        this.CartasDeLaManoAdaptadas = CartasDeLaManoAdaptadas;
    }

    public Figura getFiguraDeLaMano() {
        return FiguraDeLaMano;
    }

    public void setFiguraDeLaMano(Figura FiguraDeLaMano) {
        this.FiguraDeLaMano = FiguraDeLaMano;
    }

    public int getSaldo() {
        return Saldo;
    }

    public void setSaldo(int Saldo) {
        this.Saldo = Saldo;
    }

    public Situacion getSituacion() {
        return Situacion;
    }

    public void setSituacion(Situacion Situacion) {
        this.Situacion = Situacion;
    }

    public Apuesta getApuesta() {
        return Apuesta;
    }

    public void setApuesta(Apuesta Apuesta) {
        this.Apuesta = Apuesta;
    }

    public boolean getEstado() {
        return super.getYaInicioSesion();
    }

    public void setEstado(boolean e) {
        super.setYaInicioSesion(e);
    }

    public ArrayList<Carta> getCartasDeLaMano() {
        return CartasDeLaMano;
    }

    public void setCartasDeLaMano(ArrayList<Carta> CartasDeLaMano) {
        this.CartasDeLaMano = CartasDeLaMano;
    }

    public int getCantiCartasPedidas() {
        return CantiCartasPedidas;
    }

    public void setCantiCartasPedidas(int CantiCartasPedidas) {
        this.CantiCartasPedidas = CantiCartasPedidas;
    }

    public boolean getSigueJugando() {
        return SigueJugando;
    }

    public void setSigueJugando(boolean SigueJugando) {
        this.SigueJugando = SigueJugando;
    }

    public int getPuntajeActual() {
        return PuntajeActual;
    }

    public void setPuntajeActual(int PuntajeActual) {
        this.PuntajeActual = PuntajeActual;
    }

    private void LimpiarManoDeCartas() {
        this.CartasDeLaMano = null; //LE SACO AL JUGADOR LAS CARTAS QUE TENIA DE LA MANO PASADA, ESTO UNA VEZ CONCLUYE LA MANO
    }

    public void RecibirCartasDeLaMano(ArrayList<Carta> cartas) {
        this.LimpiarManoDeCartas();
        this.CartasDeLaMano = cartas;
    }

    public void SumarSaldo(int ganancia) {
        this.Saldo += ganancia;
    }

    public void RecibirNuevasCartas(ArrayList<Carta> cartas) {
        for (Carta c : cartas) {
            if (this.CartasDeLaMano.size() < 5) {
                this.CartasDeLaMano.add(c);
            }
        }
    }

    public void DescartarCartas(ArrayList<CartaAddapter> cartas) {
        // Iteramos de forma decreciente para evitar problemas de modificación concurrente
        for (int i = this.CartasDeLaMano.size() - 1; i >= 0; i--) {
            Carta c = this.CartasDeLaMano.get(i);

            // Iteramos la lista de cartas adaptadas
            for (int j = cartas.size() - 1; j >= 0; j--) {
                CartaAddapter ca = cartas.get(j);

                // Verificamos si la carta debe ser eliminada
                if (ca.getValorCarta() == c.getValor() && ca.getPaloCarta().equals(c.getPalo().getPalo() + "")) {
                    // Eliminamos de las listas
                    this.CartasDeLaMano.remove(i);
                    this.CartasDeLaManoAdaptadas.remove(ca);
                    break; // Salimos del bucle interno una vez eliminada
                }
            }
        }
    }

    public boolean PuedeApostar(int monto) throws PokerException {
        if (this.Situacion.equals(Situacion.PASO)) {
            throw new PokerException("Ya no puede apostar.");
        }
        if (this.Saldo < monto) {
            throw new PokerException("No posee saldo suficiente.");
        }
        return true;
    }

    public void ResetarSituacionDeLosJugadores() {
        this.setSituacion(Situacion.ACCION_PENDIENTE);
        this.setFiguraDeLaMano(null);
        //this.RecibirCartasDeLaMano(this.mesa.getCartas().RepartirCartas(4));
        this.setPuntajeActual(0);
        this.setApuesta(null);
        this.setCantiCartasPedidas(0);
        this.setSigueJugando(false);
    }

        public void RestarAlSaldo(int apuestaBase) {
        this.setSaldo(this.Saldo - apuestaBase);
    }

}
