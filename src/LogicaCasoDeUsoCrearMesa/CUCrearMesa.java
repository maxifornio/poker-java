package LogicaCasoDeUsoCrearMesa;

import Exceptions.PokerException;
import UI.UITheme;
import java.awt.*;
import javax.swing.*;

public class CUCrearMesa extends JFrame implements VistaCasoDeUsoCrearMesa {

    private ControladorCrearMesa controlador;
    private JTextField TXTCantidadDeJugadores;
    private JTextField TXTApuestaBase;
    private JTextField TXTPorcentajeDeComision;

    public CUCrearMesa() {
        initComponents();
        setLocationRelativeTo(null);
        this.controlador = new ControladorCrearMesa(this);
    }

    private void initComponents() {
        setTitle("Crear Mesa");
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent e) { Exit(); }
        });

        JPanel root = new JPanel(new GridBagLayout());
        root.setBackground(UITheme.FONDO);
        root.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.insets = new Insets(6, 0, 6, 0);

        JLabel titulo = UITheme.labelTitulo("Nueva Mesa de Juego");
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridy = 0; gbc.insets = new Insets(0, 0, 24, 0);
        root.add(titulo, gbc);

        Dimension dim = new Dimension(300, 36);
        TXTCantidadDeJugadores  = UITheme.campo(); TXTCantidadDeJugadores.setPreferredSize(dim);
        TXTApuestaBase          = UITheme.campo(); TXTApuestaBase.setPreferredSize(dim);
        TXTPorcentajeDeComision = UITheme.campo(); TXTPorcentajeDeComision.setPreferredSize(dim);

        agregarCampo(root, gbc, 1, "Cantidad de Jugadores",    TXTCantidadDeJugadores);
        agregarCampo(root, gbc, 3, "Apuesta Base ($)",         TXTApuestaBase);
        agregarCampo(root, gbc, 5, "Porcentaje de Comisión (%)", TXTPorcentajeDeComision);

        JButton btnCrear  = UITheme.botonPrimario("  Crear Mesa  ");
        JButton btnVolver = UITheme.botonPeligro("  Volver  ");
        btnCrear.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btnVolver.setFont(new Font("Segoe UI", Font.BOLD, 15));

        JPanel panelBtns = new JPanel(new GridLayout(1, 2, 14, 0));
        panelBtns.setBackground(UITheme.FONDO);
        panelBtns.add(btnCrear);
        panelBtns.add(btnVolver);

        gbc.gridy = 7; gbc.insets = new Insets(22, 0, 0, 0);
        root.add(panelBtns, gbc);

        btnCrear.addActionListener(e -> crearMesa());
        btnVolver.addActionListener(e -> Exit());
        TXTPorcentajeDeComision.addActionListener(e -> crearMesa());

        setContentPane(root);
        pack();
        setResizable(false);
    }

    private void agregarCampo(JPanel panel, GridBagConstraints gbc, int filaLabel, String texto, JComponent campo) {
        gbc.gridy = filaLabel;     gbc.insets = new Insets(8, 0, 2, 0);
        panel.add(UITheme.labelClave(texto), gbc);
        gbc.gridy = filaLabel + 1; gbc.insets = new Insets(0, 0, 4, 0);
        panel.add(campo, gbc);
    }

    private void crearMesa() {
        try {
            controlador.CrearMesa(
                Integer.parseInt(TXTCantidadDeJugadores.getText()),
                Integer.parseInt(TXTApuestaBase.getText()),
                Integer.parseInt(TXTPorcentajeDeComision.getText())
            );
        } catch (PokerException ex) {
            controlador.MostrarError(ex.getMessage());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Todos los campos deben ser números enteros.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    @Override public void mostrarError(String message) { JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE); }
    @Override public void CerrarVista() { dispose(); }
    @Override public void Exit() {
        int r = JOptionPane.showConfirmDialog(this, "¿Deseás volver?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (r == JOptionPane.YES_OPTION) controlador.Salir();
    }
}
