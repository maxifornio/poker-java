/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LogicaCasoDeUsoJugarAlPoker;

import LogicaPoker.Carta;
import panelCartasPoker.CartaPoker;

/**
 *
 * @author camac
 */
public class CartaAddapter implements CartaPoker {
    //PARA CADA CARTA TENGO Q HACER UNO DE ESTOS
    private final Carta carta;

    public CartaAddapter(Carta carta) {
        this.carta = carta;
        this.setVisible(true);
    }

    @Override
    public int getValorCarta() {
        if (this.carta.getValor() == 14) {
            return 1;
        }else {
            return this.carta.getValor();
        }
    }

    @Override
    public String getPaloCarta() {
        return this.carta.getPalo().getPalo() + "";
    }

    @Override
    public boolean estaVisible() {
        return this.carta.isEstaVisible();
    }

    @Override
    public void setVisible(boolean b) {
        this.carta.setEstaVisible(b);
    }
    
    //SI EL SETVISIBLE ESTA EN FALSE ES QUE EL JUGADOR QUIERE DESCARTAR ESA CARTA
    
}
