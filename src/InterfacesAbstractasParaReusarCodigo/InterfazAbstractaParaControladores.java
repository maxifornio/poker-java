/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package InterfacesAbstractasParaReusarCodigo;

/**
 *
 * @author camac
 */
public interface InterfazAbstractaParaControladores {

    //ESTA INTERFAZ ES PARA NO REPETIR CODIGO SINO REUSARLO, ACA IRIAN LOS METODOS GENERICOS QUE LOS CONTROLADORES COMPARTEN
    public void inicializarVista();

    public void EjecutarSiguienteCasoDeUso();

    public void Salir();
    
    public void MostrarError(String mensaje);
}
