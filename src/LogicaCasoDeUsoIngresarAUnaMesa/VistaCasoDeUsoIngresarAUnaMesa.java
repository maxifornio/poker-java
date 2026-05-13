/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package LogicaCasoDeUsoIngresarAUnaMesa;

import InterfacesAbstractasParaReusarCodigo.InterfazAbstractaParaVistas;
import StateEstadoMesa.MesaDeJuego;
import java.util.ArrayList;

/**
 *
 * @author camac
 */
public interface VistaCasoDeUsoIngresarAUnaMesa extends InterfazAbstractaParaVistas {

    public void MostrarNombreCompletoDelJugador(String nombre);

    public void MostrarSaldoActualDelJugador(int saldo);

    public void MostrarMesasAbiertas(ArrayList<String> mesas);

    public void LimpiarListaDeMesasAbiertas(ArrayList<String> vacio);

}
