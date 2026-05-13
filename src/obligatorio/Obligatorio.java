/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package obligatorio;

import InterfazGraficaLogicaLogIn.MenuInicioDeSesion;
import LogicaPoker.PrecargaDeDatos;

/**
 *
 * @author camac
 */
public class Obligatorio {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        PrecargaDeDatos.PrecargarDatos();
        new MenuInicioDeSesion().setVisible(true);
    }
    
}
