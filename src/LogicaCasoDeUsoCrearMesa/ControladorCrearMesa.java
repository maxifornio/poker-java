/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LogicaCasoDeUsoCrearMesa;

import Exceptions.PokerException;
import Fachada.EventosGenerales;
import Fachada.Fachada;
import HerenciaUsuario.Usuario;
import InterfacesAbstractasParaReusarCodigo.InterfazAbstractaParaControladores;
import StateEstadoMesa.MesaDeJuego;
import observador.Observable;
import observador.Observador;

/**
 *
 * @author camac
 */
public class ControladorCrearMesa implements Observador, InterfazAbstractaParaControladores {

    private VistaCasoDeUsoCrearMesa vista;
    /*private Usuario administrador;*/ //PARA QUE ESTOY RECIBIENDO ESTO ACA?
    private Fachada fachada; //CREO QUE ESTE SERIA EL MODELO

    public ControladorCrearMesa(VistaCasoDeUsoCrearMesa vista/*, Usuario administrador*/) {
        this.vista = vista;
        /*this.administrador = administrador;*/
        this.fachada = Fachada.getInstancia();
        this.fachada.agregarObservador(this);
        //this.inicializarVista();
    }

    @Override
    public void actualizar(Object evento, Observable origen) {
        /*if (evento.equals(EventosGenerales.MESA_CREADA)) {
            
        }*/
    }

    @Override
    public void inicializarVista() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void EjecutarSiguienteCasoDeUso() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void Salir() {
        this.vista.CerrarVista();
    }
    
    public void CrearMesa (int cantj, int apb, int porcentajeComision) throws PokerException {
        MesaDeJuego Nueva = new MesaDeJuego (cantj, apb, porcentajeComision);
        this.fachada.AgregarMesa(Nueva);
        this.vista.CerrarVista();
    }

    @Override
    public void MostrarError(String mensaje) {
        this.vista.mostrarError(mensaje);
    }

}
