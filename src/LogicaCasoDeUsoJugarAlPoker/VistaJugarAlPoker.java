/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package LogicaCasoDeUsoJugarAlPoker;

import InterfacesAbstractasParaReusarCodigo.InterfazAbstractaParaVistas;
import PolimorfismoFigura.Figura;
import java.util.ArrayList;
import panelCartasPoker.CartaPoker;

/**
 *
 * @author camac
 */
public interface VistaJugarAlPoker extends InterfazAbstractaParaVistas {

    public void MostrarListaDeFigurasDelSistema(ArrayList<String> figuras);

    public void MostrarListaDeCartasDelJugador(ArrayList<CartaPoker> cartas);

    public void MostrarNombreFiguraMasAltaDelJugador(String nombre);

    public void MostrarNumeroDeLaMesa(int numero);

    public void MostrarNombreDelJugador(String nombre);

    public void MostrarSaldoDelJugador(int saldo);

    public void MostrarNumeroDeLaManoActual(int numeroMano);

    public void MostrarListaDeRivales(ArrayList<String> rivales);

    public void MostrarValorActualDelPozo(int valor);

    public void MostrarEstadoActualDeLaMano(String estado);

    public void MostrarApuestaActual(int apuestaActual);

    public void MostrarTextoDePedidaDeCartas(String texto);

    public void MostrarNombreDelJugadorGanador(String nombre);

    public void MostrarMensajeDeGananciaAlJugadorGanador(String texto);

    public void MostrarGanaste(String ganaste);
}
