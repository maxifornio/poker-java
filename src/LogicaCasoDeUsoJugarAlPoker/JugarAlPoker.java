package LogicaCasoDeUsoJugarAlPoker;

import HerenciaUsuario.Usuario;
import StateEstadoMesa.MesaDeJuego;
import UI.UITheme;
import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.*;
import panelCartasPoker.CartaPoker;
import panelCartasPoker.PanelCartasPokerException;

public class JugarAlPoker extends JFrame implements VistaJugarAlPoker {

    private ControladorJugarAlPokerInterfaz controlador;

    // Panel de cartas
    private panelCartasPoker.PanelCartasPoker panelCartasPoker1;

    // Etiquetas de estado (barra superior)
    private JLabel LBLMostrarNumeroDeLaMesa    = UITheme.labelValor();
    private JLabel LBLMostrarNombreDelJugador  = UITheme.labelValor();
    private JLabel LBLMostrarSaldoDelJugador   = UITheme.labelValor();
    private JLabel LBLMostrarNumeroDeLaMano    = UITheme.labelValor();

    // Panel derecho - estadísticas
    private JLabel LBLMostrarNombreMejorFiguraDeLaMano = UITheme.labelValor();
    private JLabel LBLMostrarPozo              = UITheme.labelValor();
    private JLabel LBLMostrarEstadoDeLaMano    = UITheme.labelValor();
    private JLabel LBLMostrarApuestaActual     = UITheme.labelValor();

    // Listas
    private JList LSTFigurasDelSistema;
    private JList LSTRivales;

    // Mensajes zona central
    private JLabel LBLPidioCartas              = new JLabel(" ");
    private JLabel LBLMostrarJugadorGanador    = new JLabel(" ");
    private JLabel LBLMostrarTextoGanancia     = new JLabel(" ");

    // Acciones
    private JTextField TXTIniciarApuesta;
    private JButton BTNIniciarApuesta;
    private JButton BTNNoIniciarApuesta;
    private JButton BTNPagarApuesta;
    private JButton BTNPasar;
    private JButton BTNPedirNuevasCartas;
    private JButton BTNSeguirJugando;
    private JButton BTNAbandonarMesa;

    public JugarAlPoker(Usuario j, MesaDeJuego m) {
        initComponents();
        this.controlador = new ControladorJugarAlPokerInterfaz(j, m, this);
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("Mesa de Poker");
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent e) { Exit(); }
        });

        panelCartasPoker1 = new panelCartasPoker.PanelCartasPoker();

        JPanel root = new JPanel(new BorderLayout(0, 0));
        root.setBackground(UITheme.FONDO);

        root.add(crearBarraSuperior(), BorderLayout.NORTH);
        root.add(crearCentro(),        BorderLayout.CENTER);
        root.add(crearBotonesAccion(), BorderLayout.SOUTH);

        setContentPane(root);
        pack();
        setMinimumSize(new Dimension(980, 720));
    }

    // ---- Barra superior con datos de la partida ----
    private JPanel crearBarraSuperior() {
        JPanel bar = new JPanel(new FlowLayout(FlowLayout.CENTER, 28, 10));
        bar.setBackground(UITheme.FONDO_OSCURO);
        bar.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, UITheme.BORDE));

        LBLMostrarSaldoDelJugador.setForeground(UITheme.DORADO);

        agregarStatBar(bar, "Mesa #",   LBLMostrarNumeroDeLaMesa);
        agregarStatBar(bar, "Jugador:", LBLMostrarNombreDelJugador);
        agregarStatBar(bar, "Saldo: $", LBLMostrarSaldoDelJugador);
        agregarStatBar(bar, "Mano #",   LBLMostrarNumeroDeLaMano);
        return bar;
    }

    private void agregarStatBar(JPanel bar, String clave, JLabel valor) {
        JLabel k = UITheme.labelClave(clave);
        k.setForeground(UITheme.TEXTO_SEC);
        bar.add(k);
        bar.add(valor);
        JSeparator sep = new JSeparator(JSeparator.VERTICAL);
        sep.setForeground(UITheme.FONDO_PANEL);
        sep.setPreferredSize(new Dimension(1, 20));
        bar.add(sep);
    }

    // ---- Centro: cartas (izquierda) + info/listas (derecha) ----
    private JPanel crearCentro() {
        JPanel centro = new JPanel(new BorderLayout(12, 0));
        centro.setBackground(UITheme.FONDO);
        centro.setBorder(BorderFactory.createEmptyBorder(16, 16, 8, 16));

        // Panel izquierdo: cartas + mensajes
        JPanel izquierda = new JPanel(new BorderLayout(0, 12));
        izquierda.setBackground(UITheme.FONDO);

        JPanel cardWrap = new JPanel(new FlowLayout(FlowLayout.CENTER));
        cardWrap.setBackground(UITheme.FONDO_PANEL);
        cardWrap.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UITheme.BORDE, 1),
            BorderFactory.createEmptyBorder(12, 16, 12, 16)
        ));
        cardWrap.add(panelCartasPoker1);
        izquierda.add(cardWrap, BorderLayout.CENTER);

        // Panel de mensajes bajo las cartas
        JPanel msgPanel = new JPanel(new GridLayout(3, 1, 0, 2));
        msgPanel.setBackground(UITheme.FONDO_OSCURO);
        msgPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UITheme.BORDE, 1),
            BorderFactory.createEmptyBorder(6, 12, 6, 12)
        ));
        estilizarMensaje(LBLPidioCartas, UITheme.TEXTO_SEC);
        estilizarMensaje(LBLMostrarJugadorGanador, UITheme.DORADO);
        estilizarMensaje(LBLMostrarTextoGanancia, UITheme.DORADO);
        msgPanel.add(LBLPidioCartas);
        msgPanel.add(LBLMostrarJugadorGanador);
        msgPanel.add(LBLMostrarTextoGanancia);
        izquierda.add(msgPanel, BorderLayout.SOUTH);

        centro.add(izquierda, BorderLayout.CENTER);

        // Panel derecho: stats + listas
        JPanel derecha = new JPanel(new BorderLayout(0, 12));
        derecha.setBackground(UITheme.FONDO);
        derecha.setPreferredSize(new Dimension(260, 0));

        // Stats
        JPanel statsPanel = UITheme.panelConTitulo("Estado de la Mano");
        JPanel statsGrid = new JPanel(new GridLayout(4, 2, 6, 10));
        statsGrid.setBackground(UITheme.FONDO_PANEL);
        LBLMostrarPozo.setForeground(UITheme.DORADO);
        LBLMostrarApuestaActual.setForeground(UITheme.DORADO);
        agregarStat(statsGrid, "Mejor figura:",  LBLMostrarNombreMejorFiguraDeLaMano);
        agregarStat(statsGrid, "Pozo: $",        LBLMostrarPozo);
        agregarStat(statsGrid, "Estado:",        LBLMostrarEstadoDeLaMano);
        agregarStat(statsGrid, "Apuesta: $",     LBLMostrarApuestaActual);
        statsPanel.add(statsGrid, BorderLayout.CENTER);
        derecha.add(statsPanel, BorderLayout.NORTH);

        // Rivales
        JPanel panelRivales = UITheme.panelConTitulo("Rivales");
        LSTRivales = UITheme.listaEstilizada();
        panelRivales.add(UITheme.scrollEstilizado(LSTRivales), BorderLayout.CENTER);

        // Figuras
        JPanel panelFiguras = UITheme.panelConTitulo("Figuras del Sistema");
        LSTFigurasDelSistema = UITheme.listaEstilizada();
        panelFiguras.add(UITheme.scrollEstilizado(LSTFigurasDelSistema), BorderLayout.CENTER);

        JPanel listas = new JPanel(new GridLayout(2, 1, 0, 12));
        listas.setBackground(UITheme.FONDO);
        listas.add(panelRivales);
        listas.add(panelFiguras);
        derecha.add(listas, BorderLayout.CENTER);

        centro.add(derecha, BorderLayout.EAST);
        return centro;
    }

    private void agregarStat(JPanel panel, String clave, JLabel valor) {
        JLabel k = UITheme.labelClave(clave);
        panel.add(k);
        panel.add(valor);
    }

    private void estilizarMensaje(JLabel lbl, Color color) {
        lbl.setFont(UITheme.FUENTE_STAT);
        lbl.setForeground(color);
        lbl.setHorizontalAlignment(SwingConstants.CENTER);
    }

    // ---- Panel inferior: apuesta + acciones + navegación ----
    private JPanel crearBotonesAccion() {
        JPanel sur = new JPanel(new BorderLayout(0, 0));
        sur.setBackground(UITheme.FONDO_OSCURO);
        sur.setBorder(BorderFactory.createMatteBorder(2, 0, 0, 0, UITheme.BORDE));

        // Fila de apuesta
        BTNIniciarApuesta   = UITheme.botonPrimario("Iniciar Apuesta");
        BTNNoIniciarApuesta = UITheme.botonSecundario("Sin Apuesta");
        BTNPagarApuesta     = UITheme.botonPrimario("Pagar Apuesta");
        BTNPasar            = UITheme.botonSecundario("Pasar");
        BTNPedirNuevasCartas= UITheme.botonSecundario("Pedir Cartas");
        BTNSeguirJugando    = UITheme.botonPrimario("Seguir Jugando");
        BTNAbandonarMesa    = UITheme.botonPeligro("Abandonar Mesa");

        TXTIniciarApuesta = UITheme.campo();
        TXTIniciarApuesta.setText("0");
        TXTIniciarApuesta.setHorizontalAlignment(JTextField.CENTER);
        TXTIniciarApuesta.setPreferredSize(new Dimension(90, 34));

        JPanel filaApuesta = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
        filaApuesta.setBackground(UITheme.FONDO_OSCURO);
        JLabel lblMonto = UITheme.labelClave("Monto: $");
        filaApuesta.add(lblMonto);
        filaApuesta.add(TXTIniciarApuesta);
        filaApuesta.add(BTNIniciarApuesta);
        filaApuesta.add(BTNNoIniciarApuesta);
        filaApuesta.add(new JSeparator(JSeparator.VERTICAL) {{ setPreferredSize(new Dimension(1,28)); setForeground(UITheme.BORDE); }});
        filaApuesta.add(BTNPagarApuesta);
        filaApuesta.add(BTNPasar);
        filaApuesta.add(BTNPedirNuevasCartas);
        sur.add(filaApuesta, BorderLayout.CENTER);

        // Fila de navegación
        JPanel filaNav = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 8));
        filaNav.setBackground(UITheme.FONDO_OSCURO);
        filaNav.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, UITheme.FONDO_PANEL));
        filaNav.add(BTNSeguirJugando);
        filaNav.add(BTNAbandonarMesa);
        sur.add(filaNav, BorderLayout.SOUTH);

        // Listeners
        BTNIniciarApuesta.addActionListener(e   -> controlador.IniciarApuesta(getMontoApuesta()));
        BTNNoIniciarApuesta.addActionListener(e -> controlador.NoIniciarApuesta());
        BTNPagarApuesta.addActionListener(e     -> controlador.PagarApuesta());
        BTNPasar.addActionListener(e            -> controlador.Pasar());
        BTNPedirNuevasCartas.addActionListener(e-> controlador.PedirNuevasCartas());
        BTNSeguirJugando.addActionListener(e    -> controlador.SeguirJugando());
        BTNAbandonarMesa.addActionListener(e    -> controlador.AbandonarMesa());

        return sur;
    }

    private int getMontoApuesta() {
        try { return Integer.parseInt(TXTIniciarApuesta.getText().trim()); }
        catch (NumberFormatException e) { return 0; }
    }

    // ---- Implementación de VistaJugarAlPoker ----
    @Override public void MostrarNumeroDeLaMesa(int numero)                        { LBLMostrarNumeroDeLaMesa.setText(String.valueOf(numero)); }
    @Override public void MostrarNombreDelJugador(String nombre)                   { LBLMostrarNombreDelJugador.setText(nombre); }
    @Override public void MostrarSaldoDelJugador(int saldo)                        { LBLMostrarSaldoDelJugador.setText(String.valueOf(saldo)); }
    @Override public void MostrarNumeroDeLaManoActual(int numeroMano)               { LBLMostrarNumeroDeLaMano.setText(String.valueOf(numeroMano)); }
    @Override public void MostrarNombreFiguraMasAltaDelJugador(String nombre)      { LBLMostrarNombreMejorFiguraDeLaMano.setText(nombre); }
    @Override public void MostrarValorActualDelPozo(int valor)                     { LBLMostrarPozo.setText(String.valueOf(valor)); }
    @Override public void MostrarEstadoActualDeLaMano(String estado)               { LBLMostrarEstadoDeLaMano.setText(estado); }
    @Override public void MostrarApuestaActual(int apuestaActual)                  { LBLMostrarApuestaActual.setText(String.valueOf(apuestaActual)); }
    @Override public void MostrarListaDeRivales(ArrayList<String> rivales)         { LSTRivales.setListData(rivales.toArray()); }
    @Override public void MostrarListaDeFigurasDelSistema(ArrayList<String> fig)   { LSTFigurasDelSistema.setListData(fig.toArray()); }
    @Override public void MostrarTextoDePedidaDeCartas(String texto)               { LBLPidioCartas.setText(texto); }
    @Override public void MostrarNombreDelJugadorGanador(String nombre)            { LBLMostrarJugadorGanador.setText("Ganador: " + nombre); }
    @Override public void MostrarMensajeDeGananciaAlJugadorGanador(String texto)   { LBLMostrarTextoGanancia.setText(texto); }
    @Override public void MostrarGanaste(String ganaste)                           { JOptionPane.showMessageDialog(this, ganaste, "¡Felicitaciones!", JOptionPane.INFORMATION_MESSAGE); }

    @Override
    public void MostrarListaDeCartasDelJugador(ArrayList<CartaPoker> cartas) {
        try {
            panelCartasPoker1.cargarCartas(cartas);
        } catch (PanelCartasPokerException ex) {
            controlador.MostrarError(ex.getMessage());
        }
    }

    @Override public void mostrarError(String message) { JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE); }
    @Override public void CerrarVista() { dispose(); }
    @Override public void Exit() {
        int r = JOptionPane.showConfirmDialog(this, "¿Deseás salir de la mesa?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (r == JOptionPane.YES_OPTION) controlador.AbandonarMesa();
    }
}
