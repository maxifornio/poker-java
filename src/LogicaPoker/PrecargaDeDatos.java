/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LogicaPoker;

import Fachada.Fachada;
import PolimorfismoFigura.*;

/**
 *
 * @author camac
 */
public class PrecargaDeDatos {
    private static final Fachada fachada = Fachada.getInstancia();
    
    public static void PrecargarDatos () {
        fachada.CargarJugadoresGuardados();
        fachada.RegistrarUsuario("100","100", true, "A100", 0);
        fachada.RegistrarUsuario("200","101", true, "A200", 0);
        fachada.RegistrarUsuario("0","0", false, "J0", 0);
        fachada.RegistrarUsuario("1","1", false, "J1", 1000);
        fachada.RegistrarUsuario("2","2", false, "J2", 2000);
        fachada.RegistrarUsuario("3","3", false, "J3", 3000);
        fachada.RegistrarUsuario("4","4", false, "J4", 4000);
        fachada.RegistrarUsuario("5","5", false, "J5", 5000);
        fachada.RegistrarUsuario("6","6", false, "J6", 6000);
        fachada.RegistrarUsuario("7","7", false, "J7", 7000);
        fachada.RegistrarUsuario("8","8", false, "J8", 8000);
        fachada.RegistrarUsuario("9","9", false, "J9", 9000);
        
        Figura Poker = new Poker("Poker");
        Figura Escalera = new Escalera("Escalera");
        Figura Pierna = new Pierna("Pierna");
        Figura Par = new Par("Par");
        Figura SinFigura = new SinFigura("SinFigura");
        
        fachada.RegistrarFigura(Poker);
        fachada.RegistrarFigura(Escalera);
        fachada.RegistrarFigura(Pierna);
        fachada.RegistrarFigura(Par);
        fachada.RegistrarFigura(SinFigura);
        //LA LOGICA DE ESTO ES GUARDAR EN EL ARRAYLIST LAS FIGURAS DEL SISTEMA, LUEGO USARLAS PARA VER SI UNA MANO TIENE UNA FIGURA
        //DICHO METODO LO QUE HACE ES IR RECORRIENDO FIGURA A FIGURA EJECUTANDO SU METODO Y AL QUE DE TRUE HACE BREAK Y SINO DA LA SINFIGURA
    }
    
}
