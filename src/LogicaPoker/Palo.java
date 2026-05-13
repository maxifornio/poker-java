/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package LogicaPoker;

/**
 *
 * @author camac
 */
public final class Palo {

    private int Valor;
    private String Palo;

    public Palo(String Palo) {
        this.Palo = Palo.toUpperCase(); //ME ASEGURO QUE SIMEPRE ESTE EN MAYUS PARA EL METODO DEL VALOR
        this.AsignarValor(this.getPalo());
    }

    public int getValor() {
        return Valor;
    }

    public void setValor(int Valor) {
        this.Valor = Valor;
    }

    public String getPalo() {
        return this.Palo.charAt(0) + ""; //ESTO ME DA C (CORAZON), D (DIAMANTE), T (TREBOL), P (PIQUE)
    }

    public void setPalo(String Palo) {
        this.Palo = Palo;
    }

    private void AsignarValor(String palo) {
        switch (palo) {
            case "C" ->
                this.Valor = 10;
            case "D" ->
                this.Valor = 8;
            case "T" ->
                this.Valor = 6;
            case "P" ->
                this.Valor = 4;
        }
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 97 * hash + this.Valor;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Palo other = (Palo) obj;
        return this.Valor == other.Valor;
    }

}

/*CORAZON, //EN EL JAR ESTA COMO STRING CORAZON = "C"
    DIAMANTE, //EN EL JAR ESTA COMO STRING DIAMANTE = "D"
    TREBOL, //EN EL JAR ESTA COMO STRING TREBOL = "T"
    PIQUE; //EN EL JAR ESTA COMO STRING PIQUE = "P"
    //LOS PALOS ESTAN DECLARADOS DE MAYOR A MENOR EL CORAZON ES EL QUE MAS VALE Y EL PIQUE EL QUE MENOS VALE.*/
