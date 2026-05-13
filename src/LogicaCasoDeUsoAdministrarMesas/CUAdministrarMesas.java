package LogicaCasoDeUsoAdministrarMesas;

import Exceptions.PokerException;
import HerenciaUsuario.Usuario;
import UI.UITheme;
import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;

public class CUAdministrarMesas extends JFrame implements VistaCasoDeUsoAdministrarMesas {

    private ControladorAdministrarMesas controlador;
    private JList LSTMesasDefinidas;
    private JList LSTDetalleMesa;
    private JLabel LBLMostrarMontoTotalRecaudado;
    private JLabel LBLNroMesaDelDetalle;

    public CUAdministrarMesas(Usuario u) {
        initComponents();
        this.controlador = new ControladorAdministrarMesas(this, u);
        this.controlador.inicializarVista();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("Administración de Mesas");
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent e) { Exit(); }
        });

        JPanel root = new JPanel(new BorderLayout(0, 0));
        root.setBackground(UITheme.FONDO);
        root.setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));

        // ---- HEADER ----
        JPanel header = new JPanel(new BorderLayout(16, 0));
        header.setBackground(UITheme.FONDO_PANEL);
        header.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UITheme.BORDE, 1),
            BorderFactory.createEmptyBorder(12, 16, 12, 16)
        ));

        JLabel titulo = UITheme.labelTitulo("Administración de Mesas");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        header.add(titulo, BorderLayout.WEST);

        JPanel recaudadoPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        recaudadoPanel.setBackground(UITheme.FONDO_PANEL);
        LBLMostrarMontoTotalRecaudado = UITheme.labelValor();
        LBLMostrarMontoTotalRecaudado.setForeground(UITheme.DORADO);
        LBLMostrarMontoTotalRecaudado.setFont(new Font("Segoe UI", Font.BOLD, 18));
        recaudadoPanel.add(UITheme.labelClave("Total recaudado:  $"));
        recaudadoPanel.add(LBLMostrarMontoTotalRecaudado);
        header.add(recaudadoPanel, BorderLayout.EAST);

        JPanel headerWrap = new JPanel(new BorderLayout());
        headerWrap.setBackground(UITheme.FONDO);
        headerWrap.setBorder(BorderFactory.createEmptyBorder(0, 0, 16, 0));
        headerWrap.add(header);
        root.add(headerWrap, BorderLayout.NORTH);

        // ---- CONTENIDO PRINCIPAL (dos columnas) ----
        JPanel contenido = new JPanel(new GridLayout(1, 2, 16, 0));
        contenido.setBackground(UITheme.FONDO);

        // Columna izquierda: lista de mesas
        JPanel panelMesas = UITheme.panelConTitulo("Mesas Definidas");
        LSTMesasDefinidas = UITheme.listaEstilizada();
        LSTMesasDefinidas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollMesas = UITheme.scrollEstilizado(LSTMesasDefinidas);
        panelMesas.add(scrollMesas, BorderLayout.CENTER);

        JButton btnDetalle = UITheme.botonSecundario("Ver Detalle");
        btnDetalle.addActionListener(e -> detalleMesa(LSTMesasDefinidas.getSelectedIndex()));
        JPanel btnDetallePan = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 8));
        btnDetallePan.setBackground(UITheme.FONDO_PANEL);
        btnDetallePan.add(btnDetalle);
        panelMesas.add(btnDetallePan, BorderLayout.SOUTH);
        contenido.add(panelMesas);

        // Columna derecha: detalle
        JPanel panelDetalle = new JPanel(new BorderLayout());
        panelDetalle.setBackground(UITheme.FONDO_PANEL);
        panelDetalle.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UITheme.BORDE, 1),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));

        JPanel detalleHeader = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        detalleHeader.setBackground(UITheme.FONDO_PANEL);
        JLabel lblDetTit = new JLabel("Detalle de la Mesa");
        lblDetTit.setFont(UITheme.FUENTE_STAT);
        lblDetTit.setForeground(UITheme.DORADO);
        LBLNroMesaDelDetalle = UITheme.labelClave("");
        detalleHeader.add(lblDetTit);
        detalleHeader.add(LBLNroMesaDelDetalle);
        detalleHeader.setBorder(BorderFactory.createEmptyBorder(0, 0, 6, 0));
        panelDetalle.add(detalleHeader, BorderLayout.NORTH);

        LSTDetalleMesa = UITheme.listaEstilizada();
        LSTDetalleMesa.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollDetalle = UITheme.scrollEstilizado(LSTDetalleMesa);
        panelDetalle.add(scrollDetalle, BorderLayout.CENTER);
        contenido.add(panelDetalle);

        root.add(contenido, BorderLayout.CENTER);

        // ---- FOOTER ----
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.CENTER, 16, 0));
        footer.setBackground(UITheme.FONDO);
        footer.setBorder(BorderFactory.createEmptyBorder(16, 0, 0, 0));
        JButton btnCrear = UITheme.botonPrimario("  + Crear Nueva Mesa  ");
        btnCrear.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btnCrear.addActionListener(e -> EjecutarSiguienteCasoDeUso());
        footer.add(btnCrear);
        root.add(footer, BorderLayout.SOUTH);

        setContentPane(root);
        pack();
        setMinimumSize(new Dimension(820, 560));
    }

    private void detalleMesa(int index) {
        try {
            controlador.MostrarDetalleDeLaMesa(index);
        } catch (PokerException ex) {
            controlador.MostrarError(ex.getMessage());
        }
    }

    @Override public void MostrarTotalRecaudado()                       { LBLMostrarMontoTotalRecaudado.setText(String.valueOf(controlador.CalcularTotalRecaudado())); }
    @Override public void MostrarMesas(ArrayList<String> mesas)         { LSTMesasDefinidas.setListData(mesas.toArray()); }
    @Override public void MostrarDetalleMesa(ArrayList<String> manos)   { LSTDetalleMesa.setListData(manos.toArray()); }
    @Override public void EjecutarSiguienteCasoDeUso()                  { controlador.EjecutarSiguienteCasoDeUso(); }
    @Override public void mostrarError(String message)                  { JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE); }
    @Override public void CerrarVista()                                 { dispose(); }
    @Override public void Exit() {
        int r = JOptionPane.showConfirmDialog(this, "¿Deseás salir?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (r == JOptionPane.YES_OPTION) controlador.Salir();
    }
}
