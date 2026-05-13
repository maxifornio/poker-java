/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package StateEstadoMano;

import Exceptions.PokerException;
import Fachada.EventosGenerales;
import Fachada.Fachada;
import HerenciaUsuario.Jugador;
import LogicaPoker.*;
import LogicaPoker.Utilidades;
import PolimorfismoFigura.*;
import StateEstadoMesa.MesaDeJuego;
import java.util.ArrayList;
import observador.Observable;

/**
 *
 * @author camac
 */
public class Mano extends Observable {

    private EstadoMano Estado;
    private Pozo pozo;
    private MesaDeJuego mesa;
    private Apuesta apuesta = new Apuesta(0, null);
    private int NumeroDeMano;
    private Utilidades Ganador; //ESTO GUARDA AL JUGADOR QUE GANO Y CON QUE FIGURA GANO
    private final ArrayList<Jugador> JugadoresDeLaMano; //ESTOS VAN A SER LOS JUGADORES QUE ESTEN ACTIVOS EN ESTA MANO OSEA LOS QUE ESTEN APOSTANDO

    public Mano(int pozo, ArrayList<Jugador> jugadores, int nro, MesaDeJuego mesa) {
        this.Estado = new EstadoEsperandoApuesta(this);
        this.pozo = new Pozo(pozo);
        this.JugadoresDeLaMano = jugadores;
        this.NumeroDeMano = nro;
        this.mesa = mesa;
        this.EvaluarFiguraJugadores();
    }

    public Apuesta getApuesta() {
        return this.apuesta;
    }

    public void setApuesta(Apuesta apuesta) {
        this.apuesta = apuesta;
    }

    public int getNumeroDeMano() {
        return NumeroDeMano;
    }

    public void setNumeroDeMano(int NumeroDeMano) {
        this.NumeroDeMano = NumeroDeMano;
    }

    public void IniciarUnaApuesta(Jugador j, int monto) throws PokerException {
        this.Estado.IniciarApuesta(j, monto);
    }

    protected void IniciarApuesta(Jugador j, int monto) throws PokerException {
        if (this.apuesta.getValor() == 0) {
            if (monto < 1) {
                throw new PokerException("La apuesta minima es 1.");
            }
            if (this.LaApuestaSuperaElSaldoDelJugadorConMenosSaldo(monto)) {
                throw new PokerException("La apuesta maxima actual es:" + this.getSaldoJugadorConMenorSaldo() + ".");
            }
            if (j.getSituacion().equals(Situacion.NO_INICIO_APUESTA)) {
                throw new PokerException("Ya indicaste que no iniciabas apuesta.");
            }
            try {
                j.PuedeApostar(monto);
                j.setSaldo(j.getSaldo() - monto);
                this.pozo.sumar(monto);
                this.apuesta = new Apuesta(monto, j);
                j.setApuesta(apuesta);
                this.setEstado(new EstadoApuestaIniciada(this));
                j.setSituacion(Situacion.APUESTA_INICIADA);
                this.avisar(EventosGenerales.JUGADOR_CAMBIO_DE_SITUACION);
                this.avisar(EventosGenerales.JUGADOR_INICIO_UNA_APUESTA);

            } catch (PokerException ex) {
                throw new PokerException(ex.getMessage());
            }
        } else {
            throw new PokerException("Ya hay una apuesta iniciada, puede pagarla o pasar.");
        }
    }

    public void NoIniciarApuesta(Jugador j) throws PokerException {
        this.Estado.NoIniciarApuesta(j);
    }

    protected void NoIniciar(Jugador j) throws PokerException {
        if (j.getSituacion().equals(Situacion.NO_INICIO_APUESTA)) {
            throw new PokerException("Ya indicaste que ni iniciarias apuesta.");
        }
        j.setSituacion(Situacion.NO_INICIO_APUESTA);
        this.avisar(EventosGenerales.JUGADOR_CAMBIO_DE_SITUACION);
    }

    public void Pasar(Jugador j) throws PokerException {
        this.Estado.Pasar(j);
    }

    protected void PasaJugador(Jugador j) throws PokerException {
        if (j.getSituacion().equals(Situacion.PASO)) {
            throw new PokerException("Ya pasaste.");
        }
        if (j.getSituacion().equals(Situacion.APUESTA_PAGADA)) {
            throw new PokerException("Ya pagaste la apuesta, no puedes retirarte ahora.");
        }
        if (this.JugadorInicioLaApuesta(j)) {
            throw new PokerException("Tu iniciaste esta apuesta.");
        }
        j.setSituacion(Situacion.PASO);
        this.JugadoresDeLaMano.remove(j);
        this.avisar(EventosGenerales.JUGADOR_CAMBIO_DE_SITUACION);
        if (this.JugadoresDeLaMano.size() == 1) {
            Jugador ganador = this.JugadoresDeLaMano.get(0);
            this.Ganador = new Utilidades(ganador, ganador.getFiguraDeLaMano());
            this.TerminarMano(this);
            this.CrearNuevaMano(0);
            this.avisar(EventosGenerales.FINALIZO_MANO);
        }
    }

    //REVISAR LO DEL POZO
    public void CrearNuevaMano(int pozo) {
        this.mesa.CrearNuevaMano(new Mano((pozo /*+ this.mesa.getActual().getPozo().getValor()*/), this.mesa.getJugadoresQuePuedenSeguirJugando(), this.mesa.getTodasLasManos().size(), this.mesa));
    }

    public void PagarApuesta(Jugador j, int monto) throws PokerException {
        this.Estado.PagarApuesta(j, monto);
    }

    protected void PagarLaApuesta(Jugador j, int monto) throws PokerException {
        if (this.apuesta != null) {
            if (j.getSituacion().equals(Situacion.APUESTA_PAGADA)) {
                throw new PokerException("Ya pagaste la apuesta.");
            }
            if (j.getSituacion().equals(Situacion.PASO)) {
                throw new PokerException("Una vez pasas no puedes participar mas de la mano.");
            }
            if (this.JugadorInicioLaApuesta(j)) {
                throw new PokerException("Tu iniciaste esta apuesta.");
            }
            if (this.apuesta.getValor() <= j.getSaldo()) {
                j.setSaldo(j.getSaldo() - this.apuesta.getValor());
                this.pozo.sumar(monto);
                j.setSituacion(Situacion.APUESTA_PAGADA);
                this.avisar(EventosGenerales.SE_PAGO_APUESTA);
                this.avisar(EventosGenerales.JUGADOR_CAMBIO_DE_SITUACION);
            } else {
                j.setSituacion(Situacion.NO_PAGO_LA_APUESTA);
                this.avisar(EventosGenerales.JUGADOR_CAMBIO_DE_SITUACION);
                throw new PokerException("No tiene saldo suficiente.");
            }
        } else {
            throw new PokerException("No hay una apuesta actualmente.");
        }
    }

    public void PedirCartas(Jugador j, int cantidadDeCartas) throws PokerException {
        this.Estado.PedirCartas(j, cantidadDeCartas);
    }

    protected void PedirLasCartas(Jugador j, int cantidadDeCartas) throws PokerException {
        if (j.getSituacion().equals(Situacion.PIDIO_CARTAS)) {
            throw new PokerException("Ya pediste cartas.");
        }
        if (j.getSituacion().equals(Situacion.NO_PAGO_LA_APUESTA) || j.getSituacion().equals(Situacion.PASO)) {
            throw new PokerException("No pagaste la apuesta, no puedes pedir cartas nuevas.");
        }
        if (cantidadDeCartas > 0) {
            j.RecibirNuevasCartas(this.mesa.getCartas().RepartirCartas(cantidadDeCartas));
            j.setSituacion(Situacion.PIDIO_CARTAS);
            this.EvaluarFiguraJugadores();
            this.avisar(Situacion.PIDIO_CARTAS);
            this.avisar(EventosGenerales.JUGADOR_CAMBIO_DE_SITUACION);
        } else {
            throw new PokerException("No Seleccionaste cartas para cambiar.");
        }
    }

    public EstadoMano getEstado() {
        return Estado;
    }

    public void setEstado(EstadoMano estado) throws PokerException {
        this.Estado.CambiarEstado(this, estado);
    }

    protected void setEstadoInterno(EstadoMano estado) {
        this.Estado = estado;
    }

    public Pozo getPozo() {
        return pozo;
    }

    public void setPozo(Pozo pozo) {
        this.pozo = pozo;
    }

    public void SumarAlPozo(int cant) {
        this.pozo.sumar(cant);
    }

    public Utilidades getGanador() {
        return this.Ganador;
    }

    public ArrayList<Jugador> getJugadoresDeLaMano() {
        return JugadoresDeLaMano;
    }

    public void EvaluarFiguraJugadores() {
        ArrayList<Utilidades> figurasDeLaMano = new ArrayList();
        ArrayList<Figura> figurasDelSistema = Fachada.getInstancia().getFiguras();
        Figura figuraDelJugador = null; //NUNCA VA A QUEDAR EN NULL POR QUE EN CASO DE NO TENER VA A TENER LA SINFIGURA
        for (int i = 0; i < this.JugadoresDeLaMano.size(); i++) { //LE SAQUE EL <= POR EL <
            for (Figura figura : figurasDelSistema) {
                Figura f = figura.CrearNueva();
                f.setCartasDeLaFigura(this.JugadoresDeLaMano.get(i).getCartasDeLaMano());
                if (f.TieneUnaFigura()) {
                    figuraDelJugador = f;
                    figuraDelJugador.setCartasDeLaFigura(this.JugadoresDeLaMano.get(i).getCartasDeLaMano());
                    this.JugadoresDeLaMano.get(i).setFiguraDeLaMano(figuraDelJugador);
                    break;
                }
            }
            Utilidades tupla = new Utilidades(this.JugadoresDeLaMano.get(i), figuraDelJugador);
            figurasDeLaMano.add(tupla);
        }
        this.DefinirFiguraGanadora(figurasDeLaMano);
    }

    public String getNombreMejorFiguraDelJugador(Jugador j) {
        String nombre = "";
        ArrayList<Figura> figurasDelSistema = Fachada.getInstancia().getFiguras();
        for (Figura f : figurasDelSistema) {
            f.setCartasDeLaFigura(j.getCartasDeLaMano());
            if (f.TieneUnaFigura()) {
                nombre = f.getNombre();
                break;
            }
        }
        return nombre;
    }

    public void DefinirFiguraGanadora(ArrayList<Utilidades> figurasDeLaMano) {
        Utilidades GanadorDeLaMano = null;
        for (Utilidades u : figurasDeLaMano) {
            if (GanadorDeLaMano == null) {
                GanadorDeLaMano = u;
            } else {
                if (GanadorDeLaMano.compareTo(u) < 0) {
                    GanadorDeLaMano = u;
                }
            }
        }
        this.Ganador = GanadorDeLaMano;
    }

    public int getNumeroMano() {
        return this.NumeroDeMano;
    }

    private boolean LaApuestaSuperaElSaldoDelJugadorConMenosSaldo(int monto) {
        return monto > this.getSaldoJugadorConMenorSaldo();
    }

    private int getSaldoJugadorConMenorSaldo() {
        int menor = Integer.MAX_VALUE;
        for (Jugador j : this.JugadoresDeLaMano) {
            if (j.getSaldo() < menor) {
                menor = j.getSaldo();
            }
        }
        return menor;
    }

    private boolean JugadorInicioLaApuesta(Jugador j) {
        return j.equals(this.apuesta.getJugador());
    }

    public void EvaluarSituacionDeLosJugadores() throws PokerException {
        if (this.Estado instanceof EstadoEsperandoApuesta) {
            int ContadorNoIniciaronapuesta = 0;
            for (Jugador j : this.JugadoresDeLaMano) {
                if (j.getSituacion().equals(Situacion.NO_INICIO_APUESTA)) {
                    ContadorNoIniciaronapuesta++;
                }
            }
            if (ContadorNoIniciaronapuesta == this.JugadoresDeLaMano.size()) {
                this.TerminarMano(this);
                this.avisar(EventosGenerales.NADIE_INICIO_APUESTA);
            }
        }
        if (this.Estado instanceof EstadoApuestaIniciada && this.TodosLosJugadoresRealizaronAccion()) {
            int contadorPasaron = 0;
            for (Jugador j : this.JugadoresDeLaMano) {
                if (j.getSituacion().equals(Situacion.PASO)) {
                    contadorPasaron++;
                }
            }
            if (contadorPasaron == this.JugadoresDeLaMano.size() - 1) {
                this.Ganador = new Utilidades(this.apuesta.getJugador(), this.apuesta.getJugador().getFiguraDeLaMano());
                this.TerminarMano(this);
                this.avisar(EventosGenerales.TODOS_PASARON);
            }
            if (contadorPasaron < this.JugadoresDeLaMano.size() - 1) {
                this.setEstado(new EstadoPidiendoCartas(this));
                this.avisar(EventosGenerales.MANO_PIDIENDO_CARTAS);
            }
        }
        if (this.Estado instanceof EstadoPidiendoCartas) {
            int contadorPidieronCartas = 0;
            for (Jugador j : this.JugadoresDeLaMano) {
                if (j.getSituacion().equals(Situacion.PIDIO_CARTAS)) {
                    contadorPidieronCartas++;
                }
            }
            if (contadorPidieronCartas == this.JugadoresDeLaMano.size()) {
                this.TerminarMano(this);
                this.mesa.setJugadores(this.mesa.getJugadoresQuePuedenSeguirJugando());
                this.avisar(EventosGenerales.TODOS_PIDIERON_CARTAS);
            }
        }
    }

    public void AsignarGananciaAlGanadorDeLaMano() {
        Utilidades GanadorDeLaMano = this.mesa.getActual().getGanador();
        GanadorDeLaMano.getJugador().SumarSaldo(this.CalcularGanancia());
    }

    public int CalcularGanancia() {
        return this.mesa.getActual().getPozo().getValor() - ((this.mesa.getActual().getPozo().getValor() * this.mesa.getPorcentajeDeComision()) / 100);
    }

    private boolean TodosLosJugadoresRealizaronAccion() {
        boolean ret = true;
        for (Jugador j : this.JugadoresDeLaMano) {
            if (j.getSituacion().equals(Situacion.ACCION_PENDIENTE) || j.getSituacion().equals(Situacion.NO_INICIO_APUESTA)) {
                ret = false;
            }
        }
        return ret;
    }

    public void TerminarMano(Mano actual) throws PokerException {
        if (!(this.Estado instanceof EstadoTerminada)) {
            for (Jugador j : this.JugadoresDeLaMano) {
                this.mesa.PuedeSeguirJugando(j);
            }
            this.AsignarGananciaAlGanadorDeLaMano();
        }
        this.setEstado(new EstadoTerminada(this));
    }

}
