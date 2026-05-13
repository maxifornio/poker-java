/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package InterfazGraficaLogicaLogIn;

import Exceptions.UsuarioException;
import Fachada.Fachada;
import HerenciaUsuario.*;
import LogicaCasoDeUsoIngresarAUnaMesa.CUIngresarAUnaMesa;
import java.awt.Frame;

/**
 *
 * @author camac
 */
public class LogInJugador extends LogInAbstracto {

    public LogInJugador(Frame parent, boolean modal) {
        super(parent, modal, "Ingreso a la App");
    }

    @Override
    public Object llamarLogin(String Cedula, String Password) throws UsuarioException {
        return Fachada.getInstancia().LogIn(Cedula, Password, "J");
    }

    @Override
    public void proximoCasoUso(Object usuario) {
        new CUIngresarAUnaMesa((Usuario) usuario).setVisible(true);
    }

}
