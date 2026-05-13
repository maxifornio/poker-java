/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package StateEstadoMesa;

import Exceptions.PokerException;
import Fachada.EventosGenerales;
import HerenciaUsuario.*;
import LogicaCasoDeUsoAdministrarMesas.ControladorAdministrarMesas;
import StateEstadoMano.Mano;
import LogicaPoker.MazoDeCartas;
import LogicaPoker.Situacion;
import java.util.ArrayList;
import observador.Observable;

/**
 *
 * @author camac
 */
public class MesaDeJuego extends Observable {

    private ArrayList<Jugador> jugadores;
    private MazoDeCartas cartas;
    private int apuestaBase;
    private EstadoMesa estado;
    private Mano actual;
    private Mano anterior;
    private ArrayList<Mano> todasLasManos;
    private int PorcentajeDeComision;
    private int CantidadDeJugadores;
    private int NumeroDeLaMesa;

    public enum Estados {
        Abierta, Iniciada, Finalizada
    };

    public MesaDeJuego(int cantj, int apb, int pc) {
        this.PorcentajeDeComision = pc;
        this.apuestaBase = apb;
        this.CantidadDeJugadores = cantj;
        this.todasLasManos = new ArrayList();
        this.jugadores = new ArrayList();
        this.estado = new EstadoAbierta(this);
    }

    private enum EstadosPosibles {
        ABIERTA,
        INICIADA,
        FINALIZADA;
    }

    public ArrayList<Jugador> getJugadores() {
        ArrayList<Jugador> copia = new ArrayList(this.jugadores);
        return copia;
    }

    public void setJugadores(ArrayList<Jugador> jugadores) {
        this.jugadores = jugadores;
    }

    public int getApuestaBase() {
        return apuestaBase;
    }

    public void setApuestaBase(int apuestaBase) {
        this.apuestaBase = apuestaBase;
    }

    public EstadoMesa getEstado() {
        return estado;
    }

    public MazoDeCartas getCartas() {
        return cartas;
    }

    public void setCartas(MazoDeCartas cartas) {
        this.cartas = null;
        this.cartas = cartas;
    }

    public void setAnterior(Mano anterior) {
        this.anterior = anterior;
    }

    public void setTodasLasManos(ArrayList<Mano> todasLasManos) {
        this.todasLasManos = todasLasManos;
    }

    public void setPorcentajeDeComision(int PorcentajeDeComision) {
        this.PorcentajeDeComision = PorcentajeDeComision;
    }

    public void setCantidadDeJugadores(int CantidadDeJugadores) {
        this.CantidadDeJugadores = CantidadDeJugadores;
    }

    public Mano getAnterior() {
        return anterior;
    }

    public ArrayList<Mano> getTodasLasManos() {
        return todasLasManos;
    }

    public int getPorcentajeDeComision() {
        return PorcentajeDeComision;
    }

    public Mano getActual() {
        return this.actual;
    }

    public void setActual(Mano actual) {
        this.todasLasManos.add(actual);
        this.actual = actual;
        this.setCartas(new MazoDeCartas());
        this.ResetarSituacionDeLosJugadores();
        this.RestarApuestaBaseAlSaldoDelJugador();
        this.RepartirCartasNuevasALosJugadores();
        this.getActual().EvaluarFiguraJugadores();
        this.avisar(EventosGenerales.SE_SETEO_NUEVA_MANO);
    }

    public void ResetarSituacionDeLosJugadores() {
        for (Jugador j : this.jugadores) {
            j.ResetarSituacionDeLosJugadores();
        }
    }

    public void RestarApuestaBaseAlSaldoDelJugador() {
        for (Jugador j : this.jugadores) {
            j.setSaldo(j.getSaldo() - this.apuestaBase);
            this.actual.SumarAlPozo(apuestaBase);
        }
    }

    private void RepartirCartasNuevasALosJugadores() {
        for (Jugador j : this.jugadores) {
            j.RecibirCartasDeLaMano(this.cartas.RepartirCartas(4));
        }
    }

    public int getNumeroDeLaMesa() {
        return NumeroDeLaMesa;
    }

    public void setNumeroDeLaMesa(int NumeroDeLaMesa) {
        this.NumeroDeLaMesa = NumeroDeLaMesa;
    }

    public int getCantidadMinimaDeJugadores() {
        return CantidadDeJugadores;
    }

    public void setCantidadMinimaDeJugadores(int CantidadMinimaDeJugadores) {
        this.CantidadDeJugadores = CantidadMinimaDeJugadores;
    }

    protected void IngresarUnJugador(Jugador j) throws PokerException {
        if (this.jugadores.size() == this.CantidadDeJugadores) {
            throw new PokerException("La mesa ya esta llena.");
        }

        if (j.getSaldo() < (this.apuestaBase * 10)) {
            throw new PokerException("Saldo insuficiente.");
        }
        this.jugadores.add(j);
        j.RestarAlSaldo(this.apuestaBase);
        this.avisar(EventosGenerales.JUGADOR_INGRESO_MESA);
    }

    public void RevisarEstadoDeLaMesa() throws PokerException {
        if (this.jugadores.size() == this.CantidadDeJugadores) {
            this.NuevoMazoDeCartas();
            for (Jugador j : this.getJugadores()) {
                j.RecibirCartasDeLaMano(this.getCartas().RepartirCartas(4));
            }
            if (this.getActual() == null) {
                this.CrearNuevaMano(new Mano(0, this.getJugadores(), this.getTodasLasManos().size(), this));
            }
            this.getActual().getPozo().sumar(this.apuestaBase);
            this.getActual().avisar(EventosGenerales.AUMENTA_EL_POZO);
            this.setEstado(new EstadoIniciada(this));
            this.avisar(EventosGenerales.MESA_LISTA_PARA_INICIAR_JUEGO);
        }
    }

    public void setEstado(EstadoMesa estado) throws PokerException {
        this.estado.cambiarEstado(this, estado);
    }

    protected void setEstadoInterno(EstadoMesa estado) {
        this.estado = estado;
    }

    public void IngresarALaMesa(Jugador j) throws PokerException {
        this.estado.IngresaJugador(j);
    }

    public int CalcularGananciaTotal() {
        int Ganancia = 0;
        for (Mano m : this.todasLasManos) {
            Ganancia += (m.getPozo().getValor() * this.PorcentajeDeComision) / 100;
        }
        return Ganancia;
    }

    public int CalcularTotalApostadoEnLaMesa() {
        int Total = 0;
        for (Mano m : this.todasLasManos) {
            Total += m.getPozo().getValor();
        }
        return Total;
    }

    public int getNumeroManoActual() {
        if (this.todasLasManos.isEmpty()) {
            return 0;
        } else {
            return this.todasLasManos.get(this.todasLasManos.size() - 1).getNumeroMano();
        }
    }

    public void Validar() throws PokerException {

        if (this.CantidadDeJugadores < 2 || this.CantidadDeJugadores > 5) {
            throw new PokerException("Cantidad de jugadores no válida");
        }

        if (this.apuestaBase < 1) {
            throw new PokerException("Apuesta base inválida");
        }

        if (this.PorcentajeDeComision < 1 || this.PorcentajeDeComision > 50) {
            throw new PokerException("Comisión inválida");
        }

    }

    public void NuevoMazoDeCartas() {
        this.setCartas(new MazoDeCartas());
    }

    public void EliminarJugador(Jugador jugador) {
        this.jugadores.remove(jugador);
        jugador.ResetarSituacionDeLosJugadores();
        this.avisar(EventosGenerales.JUGADOR_SALIO_MESA);
    }

    public ArrayList<Jugador> getJugadoresQuePuedenSeguirJugando() {
        ArrayList<Jugador> puedeSeguirJugando = new ArrayList(this.jugadores);
        for (Jugador j : this.jugadores) {
            if (j.getSaldo() < this.apuestaBase) {
                puedeSeguirJugando.remove(j);
            }
        }
        return puedeSeguirJugando;
    }

    public void PuedeSeguirJugando(Jugador jugador) throws PokerException {
        if (!this.jugadores.contains(jugador)) {
            throw new PokerException("No tienes saldo para seguir jugando.");
        } else {
            jugador.setSigueJugando(true);
        }
    }

    public boolean TodosQuierenSeguirJugando() {
        int contadorSiguenJugando = 0;
        for (Jugador j : this.jugadores) {
            if (j.getSigueJugando()) {
                contadorSiguenJugando++;
            }
        }
        return contadorSiguenJugando == this.jugadores.size();
    }

    public boolean NadieDeseaIniciarApuesta() {
        //DA TRUE SI NADIE DESEA INICIAR UNA APUESTA
        boolean resultado = true;
        for (Jugador j : this.jugadores) {
            if (!j.getSituacion().equals(Situacion.NO_INICIO_APUESTA)) {
                resultado = false;
                break;
            }
        }
        return resultado;
    }

    public void FinalizarMesa() throws PokerException {
        this.setJugadores(new ArrayList());
        this.setEstado(new EstadoFinalizada(this));
        this.ResetarSituacionDeLosJugadores();
    }

    public boolean JugadorSigueEnLaMesa(Jugador j) {
        return this.jugadores.contains(j);
    }

    public void CrearNuevaMano(Mano m) {
        this.setActual(m);
    }

}
