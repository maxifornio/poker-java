/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LogicaPoker;

/**
 *
 * @author camac
 */
public class Pozo {

    private int Valor;

    public Pozo(int Valor) {
        this.Valor = Valor;
    }

    public int getValor() {
        return Valor;
    }
    
    public void sumar (int cant) {
        this.Valor = this.Valor + cant;
    }

}
