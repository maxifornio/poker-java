package Fachada;

import Exceptions.UsuarioException;
import HerenciaUsuario.*;
import java.util.ArrayList;
import java.util.List;

public class ControlDeUsuarios {

    private ArrayList<Usuario> Usuarios = new ArrayList();
    private ArrayList<Usuario> Jugadores = new ArrayList();
    private ArrayList<Usuario> Administradores = new ArrayList();

    public void RegistrarUsuario(String Ci, String Password, boolean es, String NombreC, int saldo) {
        if (es) {
            Usuario nuevo = new Administrador(Ci, Password, es, NombreC);
            this.Administradores.add(nuevo);
            this.Usuarios.add(nuevo);
        } else {
            Usuario nuevo = new Jugador(Ci, Password, es, NombreC, saldo);
            this.Jugadores.add(nuevo);
            this.Usuarios.add(nuevo);
        }
    }

    public void RegistrarNuevoJugador(String Ci, String Password, String NombreC, int saldo) throws UsuarioException {
        for (Usuario u : Usuarios) {
            if (u.getCedula().equals(Ci)) {
                throw new UsuarioException("Ya existe un usuario con esa cédula.");
            }
        }
        Usuario nuevo = new Jugador(Ci, Password, false, NombreC, saldo);
        this.Jugadores.add(nuevo);
        this.Usuarios.add(nuevo);
    }

    public List<PersistenciaUsuarios.UsuarioDTO> getJugadoresRegistrados() {
        List<PersistenciaUsuarios.UsuarioDTO> lista = new ArrayList<>();
        for (Usuario u : Jugadores) {
            lista.add(new PersistenciaUsuarios.UsuarioDTO(
                u.getCedula(), u.getPassword(), u.getNombreCompleto(), false, ((Jugador) u).getSaldo()
            ));
        }
        return lista;
    }

    public Usuario LogIn(String Ci, String Password, String tipo) throws UsuarioException {
        Usuario u = null;
        for (Usuario usu : this.Usuarios) {
            if (usu.getCedula().equals(Ci) && usu.getPassword().equals(Password)) {
                if ((tipo.equals("J") && usu instanceof Jugador)
                        || (tipo.equals("A") && usu instanceof Administrador)) {
                    u = usu;
                    break;
                }
            }
        }
        if (u != null) {
            if (u.getYaInicioSesion()) {
                throw new UsuarioException("Acceso denegado, el usuario ya esta logueado.");
            } else {
                u.setYaInicioSesion(true);
                return u;
            }
        } else {
            throw new UsuarioException("Credenciales incorrectas.");
        }
    }
}
