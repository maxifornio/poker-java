package LogicaCasoDeUsoIngresarAUnaMesa;

import Exceptions.PokerException;
import HerenciaUsuario.Usuario;
import UI.UITheme;
import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;

public class CUIngresarAUnaMesa extends JFrame implements VistaCasoDeUsoIngresarAUnaMesa {

    private ControladorIngresarAUnaMesa controlador;
    private JList LSTMesasAbiertas;
    private JLabel LBLMostrarNombreJugador;
    private JLabel LBLMostrarSaldo;

    public CUIngresarAUnaMesa(Usuario u) {
        initComponents();
        this.controlador = new ControladorIngresarAUnaMesa(this, u);
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("Ingresar a una Mesa");
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent e) { Exit(); }
        });

        JPanel root = new JPanel(new BorderLayout(0, 0));
        root.setBackground(UITheme.FONDO);
        root.setBorder(BorderFactory.createEmptyBorder(24, 30, 24, 30));

        // ---- Encabezado ----
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(UITheme.FONDO);
        header.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

        JLabel titulo = UITheme.labelTitulo("♠  Ingresar a una Mesa  ♠");
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        header.add(titulo, BorderLayout.CENTER);

        // Info jugador
        JPanel infoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 24, 6));
        infoPanel.setBackground(UITheme.FONDO_PANEL);
        infoPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UITheme.BORDE, 1),
            BorderFactory.createEmptyBorder(4, 8, 4, 8)
        ));

        LBLMostrarNombreJugador = UITheme.labelValor();
        LBLMostrarSaldo         = UITheme.labelValor();
        LBLMostrarSaldo.setForeground(UITheme.DORADO);

        infoPanel.add(UITheme.labelClave("Jugador:"));
        infoPanel.add(LBLMostrarNombreJugador);
        infoPanel.add(Box.createHorizontalStrut(12));
        infoPanel.add(UITheme.labelClave("Saldo:  $"));
        infoPanel.add(LBLMostrarSaldo);
        header.add(infoPanel, BorderLayout.SOUTH);

        root.add(header, BorderLayout.NORTH);

        // ---- Lista de mesas ----
        JPanel centerPanel = new JPanel(new BorderLayout(0, 8));
        centerPanel.setBackground(UITheme.FONDO);

        JLabel lblMesas = UITheme.labelSubtitulo("Mesas disponibles:");
        lblMesas.setBorder(BorderFactory.createEmptyBorder(0, 2, 6, 0));
        centerPanel.add(lblMesas, BorderLayout.NORTH);

        LSTMesasAbiertas = UITheme.listaEstilizada();
        LSTMesasAbiertas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scroll = UITheme.scrollEstilizado(LSTMesasAbiertas);
        scroll.setPreferredSize(new Dimension(500, 220));
        centerPanel.add(scroll, BorderLayout.CENTER);

        root.add(centerPanel, BorderLayout.CENTER);

        // ---- Botón ----
        JPanel south = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 14));
        south.setBackground(UITheme.FONDO);
        JButton btnIngresar = UITheme.botonPrimario("  Ingresar a la Mesa  ");
        btnIngresar.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btnIngresar.addActionListener(e -> ingresar(LSTMesasAbiertas.getSelectedIndex()));
        south.add(btnIngresar);
        root.add(south, BorderLayout.SOUTH);

        setContentPane(root);
        pack();
        setMinimumSize(new Dimension(560, 420));
    }

    private void ingresar(int index) {
        try {
            controlador.Ingresar(index);
        } catch (PokerException ex) {
            controlador.MostrarError(ex.getMessage());
        }
    }

    @Override public void MostrarNombreCompletoDelJugador(String nombre) { LBLMostrarNombreJugador.setText(nombre); }
    @Override public void MostrarSaldoActualDelJugador(int saldo)         { LBLMostrarSaldo.setText(String.valueOf(saldo)); }
    @Override public void MostrarMesasAbiertas(ArrayList<String> mesas)   { LSTMesasAbiertas.setListData(mesas.toArray()); }
    @Override public void LimpiarListaDeMesasAbiertas(ArrayList<String> v){ LSTMesasAbiertas.setListData(v.toArray()); }
    @Override public void mostrarError(String message) { JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE); }
    @Override public void CerrarVista() { dispose(); }
    @Override public void Exit() {
        int r = JOptionPane.showConfirmDialog(this, "¿Deseás salir?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (r == JOptionPane.YES_OPTION) controlador.Salir();
    }
}
