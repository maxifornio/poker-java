package Fachada;

import Exceptions.PokerException;
import Exceptions.UsuarioException;
import HerenciaUsuario.Usuario;
import PolimorfismoFigura.*;
import StateEstadoMesa.MesaDeJuego;
import java.util.ArrayList;
import java.util.List;
import observador.Observable;

public class Fachada extends Observable {

    private ControlDeUsuarios CU = new ControlDeUsuarios();
    private ControlDePoker CP = new ControlDePoker();
    private static Fachada instancia;

    public static Fachada getInstancia() {
        if (instancia == null) {
            instancia = new Fachada();
        }
        return instancia;
    }

    public void RegistrarUsuario(String Ci, String Password, boolean es, String NombreC, int saldo) {
        this.CU.RegistrarUsuario(Ci, Password, es, NombreC, saldo);
    }

    public void RegistrarNuevoJugador(String Ci, String Password, String NombreC, int saldo) throws UsuarioException {
        this.CU.RegistrarNuevoJugador(Ci, Password, NombreC, saldo);
        guardarJugadores();
    }

    public void CargarJugadoresGuardados() {
        List<PersistenciaUsuarios.UsuarioDTO> guardados = PersistenciaUsuarios.cargar();
        for (PersistenciaUsuarios.UsuarioDTO dto : guardados) {
            try {
                this.CU.RegistrarNuevoJugador(dto.cedula, dto.password, dto.nombreCompleto, dto.saldo);
            } catch (UsuarioException e) {
                // ya existe (precargado), ignorar
            }
        }
    }

    private void guardarJugadores() {
        PersistenciaUsuarios.guardar(this.CU.getJugadoresRegistrados());
    }

    public void RegistrarFigura(Figura f) {
        this.CP.RegistrarFigura(f);
    }

    public Usuario LogIn(String Ci, String Password, String tipo) throws UsuarioException {
        return this.CU.LogIn(Ci, Password, tipo);
    }

    public ArrayList<Figura> getFiguras() {
        return this.CP.getFiguras();
    }

    public ArrayList<MesaDeJuego> getMesas() {
        return this.CP.getMesas();
    }

    public ArrayList<MesaDeJuego> getMesasAbiertas() {
        return this.CP.getMesasAbiertas();
    }

    public void AgregarMesa(MesaDeJuego mesa) throws PokerException {
        this.CP.RegistrarMesa(mesa);
    }
}
