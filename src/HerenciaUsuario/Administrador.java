/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package HerenciaUsuario;

import Exceptions.PokerException;

/**
 *
 * @author camac
 */
public class Administrador extends Usuario {

    public Administrador(String Cedula, String Password, boolean esAdmin, String NombreCompleto) {
        super(Cedula, Password, esAdmin, NombreCompleto);
    }

    public boolean getEstado() {
        return super.getYaInicioSesion();
    }

    public void setEstado(boolean e) {
        super.setYaInicioSesion(e);
    }

}
