/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package HerenciaUsuario;

import Exceptions.PokerException;
import java.util.Objects;

/**
 *
 * @author camac
 */
public abstract class Usuario {
    private String Cedula;
    private String Password;
    private boolean esAdmin;
    private String NombreCompleto;
    private boolean YaInicioSesion;

    public Usuario(String Cedula, String Password, boolean esAdmin, String NombreCompleto) {
        this.Cedula = Cedula;
        this.Password = Password;
        this.esAdmin = esAdmin;
        this.NombreCompleto = NombreCompleto;
        this.YaInicioSesion = false;
    }

    public String getCedula() {
        return Cedula;
    }

    public String getPassword() {
        return Password;
    }

    public boolean isEsAdmin() {
        return esAdmin;
    }

    public void setEsAdmin(boolean esAdmin) {
        this.esAdmin = esAdmin;
    }

    public String getNombreCompleto() {
        return NombreCompleto;
    }

    public void setNombreCompleto(String NombreCompleto) {
        this.NombreCompleto = NombreCompleto;
    }

    public boolean getYaInicioSesion() {
        return YaInicioSesion;
    }

    public void setYaInicioSesion(boolean YaInicioSesion) {
        this.YaInicioSesion = YaInicioSesion;
    }
    
    

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 67 * hash + Objects.hashCode(this.Cedula);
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
        final Usuario other = (Usuario) obj;
        return Objects.equals(this.Cedula, other.Cedula);
    }

    @Override
    public String toString() {
        return "Cedula: " + this.getCedula();
    }
    
}
