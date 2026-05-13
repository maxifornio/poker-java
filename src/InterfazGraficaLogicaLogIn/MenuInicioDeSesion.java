package InterfazGraficaLogicaLogIn;

import UI.UITheme;
import java.awt.*;
import javax.swing.*;

public class MenuInicioDeSesion extends JFrame {

    public MenuInicioDeSesion() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("Poker");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel root = new JPanel(new GridBagLayout());
        root.setBackground(UITheme.FONDO);
        root.setBorder(BorderFactory.createEmptyBorder(50, 60, 50, 60));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.insets = new Insets(8, 0, 8, 0);

        // Título
        JLabel titulo = UITheme.labelTitulo("♠  Bienvenido al Poker  ♠");
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 28));
        gbc.gridy = 0; gbc.insets = new Insets(0, 0, 30, 0);
        root.add(titulo, gbc);

        // Separador
        JSeparator sep = new JSeparator();
        sep.setForeground(UITheme.BORDE);
        gbc.gridy = 1; gbc.insets = new Insets(0, 0, 24, 0);
        root.add(sep, gbc);

        // Botones
        JButton btnJugador = UITheme.botonPrimario("  Ingresar como Jugador  ");
        JButton btnAdmin   = UITheme.botonSecundario("  Ingresar como Administrador  ");
        JButton btnReg     = new JButton("¿No tenés cuenta? Registrarse");

        btnJugador.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btnAdmin.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btnReg.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btnReg.setForeground(UITheme.TEXTO_SEC);
        btnReg.setBackground(UITheme.FONDO);
        btnReg.setBorderPainted(false);
        btnReg.setFocusPainted(false);
        btnReg.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnReg.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) { btnReg.setForeground(UITheme.DORADO); }
            public void mouseExited(java.awt.event.MouseEvent e)  { btnReg.setForeground(UITheme.TEXTO_SEC); }
        });

        gbc.insets = new Insets(6, 0, 6, 0);
        gbc.gridy = 2; root.add(btnJugador, gbc);
        gbc.gridy = 3; root.add(btnAdmin, gbc);

        JSeparator sep2 = new JSeparator();
        sep2.setForeground(UITheme.FONDO_PANEL);
        gbc.gridy = 4; gbc.insets = new Insets(14, 0, 4, 0);
        root.add(sep2, gbc);

        gbc.gridy = 5; gbc.insets = new Insets(2, 0, 0, 0);
        root.add(btnReg, gbc);

        btnJugador.addActionListener(e -> new LogInJugador(this, false).setVisible(true));
        btnAdmin.addActionListener(e -> new LogInAdministrador(this, false).setVisible(true));
        btnReg.addActionListener(e -> new RegistroJugador(this, false).setVisible(true));

        setContentPane(root);
        pack();
        setMinimumSize(new Dimension(420, 320));
    }
}
