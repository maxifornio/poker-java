package InterfazGraficaLogicaLogIn;

import Exceptions.UsuarioException;
import Fachada.Fachada;
import UI.UITheme;
import java.awt.*;
import javax.swing.*;

public class RegistroJugador extends JDialog {

    private JTextField TXTCedula;
    private JPasswordField PFPassword;
    private JPasswordField PFConfirmar;
    private JTextField TXTNombre;
    private JTextField TXTSaldo;

    public RegistroJugador(Frame parent, boolean modal) {
        super(parent, modal);
        setTitle("Crear cuenta");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        initComponents();
        pack();
        setResizable(false);
        setLocationRelativeTo(parent);
    }

    private void initComponents() {
        JPanel root = new JPanel(new GridBagLayout());
        root.setBackground(UITheme.FONDO);
        root.setBorder(BorderFactory.createEmptyBorder(30, 40, 25, 40));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.insets = new Insets(6, 0, 6, 0);

        // Título
        JLabel titulo = UITheme.labelTitulo("Crear cuenta de Jugador");
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        gbc.gridy = 0; gbc.insets = new Insets(0, 0, 22, 0);
        root.add(titulo, gbc);

        Dimension dimCampo = new Dimension(280, 36);
        TXTCedula   = UITheme.campo();   TXTCedula.setPreferredSize(dimCampo);
        PFPassword  = UITheme.campoClave(); PFPassword.setPreferredSize(dimCampo);
        PFConfirmar = UITheme.campoClave(); PFConfirmar.setPreferredSize(dimCampo);
        TXTNombre   = UITheme.campo();   TXTNombre.setPreferredSize(dimCampo);
        TXTSaldo    = UITheme.campo();   TXTSaldo.setText("1000"); TXTSaldo.setPreferredSize(dimCampo);

        agregarCampo(root, gbc, 1, "Cédula",              TXTCedula);
        agregarCampo(root, gbc, 3, "Contraseña",          PFPassword);
        agregarCampo(root, gbc, 5, "Confirmar contraseña",PFConfirmar);
        agregarCampo(root, gbc, 7, "Nombre completo",     TXTNombre);
        agregarCampo(root, gbc, 9, "Saldo inicial",       TXTSaldo);

        // Botones
        JPanel panelBtns = new JPanel(new GridLayout(1, 2, 12, 0));
        panelBtns.setBackground(UITheme.FONDO);
        JButton btnRegistrar = UITheme.botonPrimario("Registrarse");
        JButton btnCancelar  = UITheme.botonPeligro("Cancelar");
        panelBtns.add(btnRegistrar);
        panelBtns.add(btnCancelar);

        gbc.gridy = 11; gbc.insets = new Insets(18, 0, 0, 0);
        root.add(panelBtns, gbc);

        btnRegistrar.addActionListener(e -> registrar());
        btnCancelar.addActionListener(e -> dispose());

        setContentPane(root);
    }

    private void agregarCampo(JPanel panel, GridBagConstraints gbc, int filaLabel, String texto, JComponent campo) {
        gbc.gridy = filaLabel;     gbc.insets = new Insets(6, 0, 2, 0);
        panel.add(UITheme.labelClave(texto), gbc);
        gbc.gridy = filaLabel + 1; gbc.insets = new Insets(0, 0, 4, 0);
        panel.add(campo, gbc);
    }

    private void registrar() {
        String cedula    = TXTCedula.getText().trim();
        String password  = new String(PFPassword.getPassword());
        String confirmar = new String(PFConfirmar.getPassword());
        String nombre    = TXTNombre.getText().trim();
        String saldoStr  = TXTSaldo.getText().trim();

        if (cedula.isEmpty() || password.isEmpty() || nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (!password.equals(confirmar)) {
            JOptionPane.showMessageDialog(this, "Las contraseñas no coinciden.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (password.length() < 3) {
            JOptionPane.showMessageDialog(this, "La contraseña debe tener al menos 3 caracteres.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        int saldo;
        try {
            saldo = Integer.parseInt(saldoStr);
            if (saldo < 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El saldo debe ser un número positivo.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        try {
            Fachada.getInstancia().RegistrarNuevoJugador(cedula, password, nombre, saldo);
            JOptionPane.showMessageDialog(this, "¡Cuenta creada! Ya podés iniciar sesión.", "Registro exitoso", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } catch (UsuarioException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
