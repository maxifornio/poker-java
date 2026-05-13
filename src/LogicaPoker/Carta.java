/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LogicaPoker;

/**
 *
 * @author camac
 */
public class Carta implements Comparable {

    private final int Valor; //14 (AS), 13 (K), 12 (Q), 11 (J), 10, 9, 8, 7, 6, 5, 4, 3, 2 ESOS SON LOS VALORES
    private final Palo Palo; //CORAZON = 10, DIAMANTE = 8, TREBOL = 6, PIQUE = 4 (LOS VALORES DE LOS PALOS)
    private boolean Descartar;
    private boolean EstaVisible;

    public Carta(int Valor, Palo Palo) {
        this.Valor = Valor;
        this.Palo = Palo;
        this.Descartar = false;
        this.EstaVisible = true;
    }

    public boolean isEstaVisible() {
        return EstaVisible;
    }

    public void setEstaVisible(boolean EstaVisible) {
        this.EstaVisible = EstaVisible;
    }

    public int getValor() {
        return Valor;
    }

    public Palo getPalo() {
        return Palo;
    }

    public boolean isDescartar() {
        return Descartar;
    }

    public void setDescartar(boolean Descartar) {
        this.Descartar = Descartar;
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 53 * hash + this.Valor;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        final Carta other = (Carta) obj;
        return this.Valor == other.Valor && this.Palo.equals(other.getPalo());
    }

    @Override
    public int compareTo(Object o) {
        Carta otraCarta = (Carta) o;
        return Integer.compare(this.Valor, otraCarta.getValor());
        //0 SI SON IGUALES EN VALOR
        //UN NUMERO <0 SI THIS.VALOR < OTRACARTA.VALOR
        //UN NUMERO POSITIVO SI THIS.VALOR > OTRACARTA.VALOR
        //EL DIA QUE ESTE EVALUANDO CARTAS, SI ESTE COMPARETO DA 0 ENTONCES AHI EVALUO EL PALO
    }

}
