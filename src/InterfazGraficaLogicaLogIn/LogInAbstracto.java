package InterfazGraficaLogicaLogIn;

import Exceptions.UsuarioException;
import UI.UITheme;
import java.awt.*;
import javax.swing.*;

public abstract class LogInAbstracto extends JDialog {

    protected JTextField TXTCedula;
    protected JPasswordField PFPassword;

    public LogInAbstracto(Frame parent, boolean modal, String titulo) {
        super(parent, modal);
        setTitle(titulo);
        initComponents();
        pack();
        setResizable(false);
        setLocationRelativeTo(parent);
    }

    private void initComponents() {
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel root = new JPanel(new GridBagLayout());
        root.setBackground(UITheme.FONDO);
        root.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.insets = new Insets(6, 0, 6, 0);

        // Ícono + título
        JLabel iconLbl = new JLabel("♠", SwingConstants.CENTER);
        iconLbl.setFont(new Font("Segoe UI", Font.PLAIN, 36));
        iconLbl.setForeground(UITheme.DORADO);
        gbc.gridy = 0; gbc.insets = new Insets(0, 0, 4, 0);
        root.add(iconLbl, gbc);

        JLabel titulo = UITheme.labelTitulo("Iniciar Sesión");
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        gbc.gridy = 1; gbc.insets = new Insets(0, 0, 20, 0);
        root.add(titulo, gbc);

        // Campos
        TXTCedula = UITheme.campo();
        TXTCedula.setPreferredSize(new Dimension(260, 36));
        PFPassword = UITheme.campoClave();
        PFPassword.setPreferredSize(new Dimension(260, 36));

        gbc.insets = new Insets(4, 0, 2, 0);
        gbc.gridy = 2; root.add(UITheme.labelClave("Cédula"), gbc);
        gbc.gridy = 3; gbc.insets = new Insets(0, 0, 10, 0); root.add(TXTCedula, gbc);
        gbc.gridy = 4; gbc.insets = new Insets(4, 0, 2, 0); root.add(UITheme.labelClave("Contraseña"), gbc);
        gbc.gridy = 5; gbc.insets = new Insets(0, 0, 20, 0); root.add(PFPassword, gbc);

        // Botón
        JButton btnIngresar = UITheme.botonPrimario("Ingresar");
        btnIngresar.setFont(new Font("Segoe UI", Font.BOLD, 15));
        gbc.gridy = 6; gbc.insets = new Insets(0, 0, 0, 0);
        root.add(btnIngresar, gbc);

        btnIngresar.addActionListener(e -> logIn());
        PFPassword.addActionListener(e -> logIn());

        setContentPane(root);
    }

    private void logIn() {
        String cedula   = TXTCedula.getText().trim();
        String password = new String(PFPassword.getPassword());
        try {
            Object usuario = llamarLogin(cedula, password);
            proximoCasoUso(usuario);
            dispose();
        } catch (UsuarioException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), getTitle(), JOptionPane.ERROR_MESSAGE);
        }
    }

    public abstract Object llamarLogin(String Cedula, String Password) throws UsuarioException;

    public abstract void proximoCasoUso(Object usuario);
}
