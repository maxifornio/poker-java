/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package LogicaCasoDeUsoJugarAlPoker;

import InterfacesAbstractasParaReusarCodigo.InterfazAbstractaParaVistas;

/**
 *
 * @author camac
 */
public interface VistaCasoDeUsoJugarAlPoker extends InterfazAbstractaParaVistas {

    public void MostrarNombreDelJugador(String nombre);

    public void MostranNumeroDeLaMesa(int numero);
    
    public void MostrarMensajeDeEspera(String mensaje);
    
    public void IniciarJuegoDePoker ();
}
