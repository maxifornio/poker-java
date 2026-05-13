/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package LogicaCasoDeUsoAdministrarMesas;

import InterfacesAbstractasParaReusarCodigo.InterfazAbstractaParaVistas;
import StateEstadoMano.Mano;
import StateEstadoMesa.MesaDeJuego;
import java.util.ArrayList;

/**
 *
 * @author camac
 */
public interface VistaCasoDeUsoAdministrarMesas extends InterfazAbstractaParaVistas {

    public void MostrarTotalRecaudado();

    public void MostrarMesas(ArrayList<String> mesas);
    
    public void MostrarDetalleMesa(ArrayList<String> manos);
    
    public void EjecutarSiguienteCasoDeUso();

}
