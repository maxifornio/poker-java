/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package InterfazGraficaLogicaLogIn;

import Exceptions.UsuarioException;
import Fachada.Fachada;
import HerenciaUsuario.Usuario;
import LogicaCasoDeUsoAdministrarMesas.CUAdministrarMesas;
import java.awt.Frame;

/**
 *
 * @author camac
 */
public class LogInAdministrador extends LogInAbstracto {
    
    public LogInAdministrador(Frame parent, boolean modal) {
        super(parent, modal, "Ingreso a la App");
    }

    @Override
    public Object llamarLogin(String Cedula, String Password) throws UsuarioException {
        return Fachada.getInstancia().LogIn(Cedula, Password, "A");
    }

    @Override
    public void proximoCasoUso(Object usuario) {
        new CUAdministrarMesas((Usuario) usuario).setVisible(true);
    }
    
}
