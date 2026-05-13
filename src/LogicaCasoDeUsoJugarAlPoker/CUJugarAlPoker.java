package LogicaCasoDeUsoJugarAlPoker;

import HerenciaUsuario.Usuario;
import StateEstadoMesa.MesaDeJuego;
import UI.UITheme;
import java.awt.*;
import javax.swing.*;

public class CUJugarAlPoker extends JFrame implements VistaCasoDeUsoJugarAlPoker {

    private ControladorJugarAlPoker controlador;
    private JLabel LBLMostrarNombreJugador;
    private JLabel LBLMostrarNumeroDeLaMesa;
    private JLabel LBLMensajeDeEspera;

    public CUJugarAlPoker(Usuario jug, MesaDeJuego mesa) {
        initComponents();
        this.controlador = new ControladorJugarAlPoker(this, jug, mesa);
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("Sala de Espera");
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent e) { Exit(); }
        });

        JPanel root = new JPanel(new GridBagLayout());
        root.setBackground(UITheme.FONDO);
        root.setBorder(BorderFactory.createEmptyBorder(40, 60, 40, 60));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.insets = new Insets(8, 0, 8, 0);

        // Título
        JLabel titulo = new JLabel("♠  Sala de Espera  ♠", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 26));
        titulo.setForeground(UITheme.DORADO);
        gbc.gridy = 0; gbc.insets = new Insets(0, 0, 28, 0);
        root.add(titulo, gbc);

        // Info del jugador y mesa
        JPanel infoPanel = new JPanel(new GridLayout(2, 2, 12, 10));
        infoPanel.setBackground(UITheme.FONDO_PANEL);
        infoPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UITheme.BORDE, 1),
            BorderFactory.createEmptyBorder(14, 20, 14, 20)
        ));

        LBLMostrarNombreJugador  = UITheme.labelValor();
        LBLMostrarNumeroDeLaMesa = UITheme.labelValor();
        LBLMostrarNumeroDeLaMesa.setForeground(UITheme.DORADO);

        infoPanel.add(UITheme.labelClave("Jugador:"));
        infoPanel.add(LBLMostrarNombreJugador);
        infoPanel.add(UITheme.labelClave("Mesa #:"));
        infoPanel.add(LBLMostrarNumeroDeLaMesa);

        gbc.gridy = 1; gbc.insets = new Insets(0, 0, 20, 0);
        root.add(infoPanel, gbc);

        // Mensaje de espera
        LBLMensajeDeEspera = new JLabel(" ", SwingConstants.CENTER);
        LBLMensajeDeEspera.setFont(new Font("Segoe UI", Font.BOLD, 15));
        LBLMensajeDeEspera.setForeground(UITheme.TEXTO_SEC);
        LBLMensajeDeEspera.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UITheme.FONDO_PANEL, 1),
            BorderFactory.createEmptyBorder(10, 16, 10, 16)
        ));
        LBLMensajeDeEspera.setOpaque(true);
        LBLMensajeDeEspera.setBackground(UITheme.FONDO_OSCURO);
        gbc.gridy = 2; gbc.insets = new Insets(0, 0, 24, 0);
        root.add(LBLMensajeDeEspera, gbc);

        // Botón salir
        JButton btnSalir = UITheme.botonPeligro("Abandonar la espera");
        btnSalir.addActionListener(e -> Exit());
        gbc.gridy = 3; gbc.insets = new Insets(0, 0, 0, 0);
        root.add(btnSalir, gbc);

        setContentPane(root);
        pack();
        setMinimumSize(new Dimension(420, 320));
        setResizable(false);
    }

    @Override public void MostrarNombreDelJugador(String nombre)   { LBLMostrarNombreJugador.setText(nombre); }
    @Override public void MostranNumeroDeLaMesa(int numero)        { LBLMostrarNumeroDeLaMesa.setText(String.valueOf(numero)); }
    @Override public void MostrarMensajeDeEspera(String mensaje)   { LBLMensajeDeEspera.setText(mensaje); }
    @Override public void IniciarJuegoDePoker()                    { controlador.EjecutarSiguienteCasoDeUso(); }
    @Override public void mostrarError(String message)             { JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE); }
    @Override public void CerrarVista()                            { dispose(); }
    @Override public void Exit() {
        int r = JOptionPane.showConfirmDialog(this, "¿Deseás abandonar la espera?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (r == JOptionPane.YES_OPTION) controlador.Salir();
    }
}
