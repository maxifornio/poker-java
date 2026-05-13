/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LogicaPoker;

import Fachada.Fachada;
import PolimorfismoFigura.Figura;
import java.util.ArrayList;
import java.util.Collections;

/**
 *
 * @author camac
 */
public class MazoDeCartas {

    private ArrayList<Carta> Cartas;

    public MazoDeCartas() {
        this.Cartas = this.CagrarCartasAlMazo();
    }

    public ArrayList<Carta> getCartas() {
        return Cartas;
    }

    private ArrayList<Carta> CagrarCartasAlMazo() {
        this.VaciarMazoDeCartas();
        ArrayList<Carta> cartas = new ArrayList();
        String[] palos = {"CORAZON", "DIAMANTE", "TREBOL", "PIQUE"};

        for (String nombrePalo : palos) { //LO QUE HAGO ACA ES RECORRER LOS PALOS Y CREO 13 CARTAS PARA CADA PALO DESDE EL 2 AL AS (14)
            Palo palo = new Palo(nombrePalo);
            for (int i = 2; i <= 14; i++) {
                Carta carta = new Carta(i, palo);
                cartas.add(carta);
            }
        }

        return cartas;
    }

    private void VaciarMazoDeCartas() {
        this.Cartas = new ArrayList();
    }

    private void MezclarLasCartasDelMazo() {
        Collections.shuffle(Cartas);
    }

    public ArrayList<Carta> RepartirCartas(int CartasSolicitadas) {
        this.MezclarLasCartasDelMazo();
        ArrayList<Carta> cartas = new ArrayList();
        for (int i = 0; i <= CartasSolicitadas; i++) {
            cartas.add(this.Cartas.get(i));
            this.Cartas.remove(this.Cartas.get(i));
        }
        return cartas;
    }
}


/*
RESPALDO METODO REPARTIR:
public void RepartirCartas(ArrayList<Jugador> jugadores) {
        this.MezclarLasCartasDelMazo();
        for (Jugador j : jugadores) {
            ArrayList<Carta> cartas = new ArrayList();
            for (int i = 0; i <= jugadores.size(); i++) {
                cartas.add(this.Cartas.get(i));
                this.Cartas.remove(this.Cartas.get(i));
                //LE AGREGO UNA CARTA AL MAZO QUE LE VOY A DAR AL JUGADOR Y PARA QUE NO SE PUEDAN REPETIR LA SACO DEL MAZO ASI NO LE ODY LA MISMA A OTRO.
            }
            j.RecibirCartasDeLaMano(cartas);
        }
    }
 */

 /*
RESPALDO CARGAR CARTAS:
for (int valor = 1; valor <= 13; valor++) {
            for (Palo palo : Palo.values()) {
                Carta carta = new Carta(valor, palo);
                this.Cartas.add(carta);
            }
  }
 */
