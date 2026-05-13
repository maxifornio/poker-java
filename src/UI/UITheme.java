package UI;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.plaf.basic.BasicScrollBarUI;

public class UITheme {

    // Colores
    public static final Color FONDO          = new Color(0x1B4332);
    public static final Color FONDO_PANEL    = new Color(0x2D6A4F);
    public static final Color FONDO_OSCURO   = new Color(0x122B20);
    public static final Color FONDO_INPUT    = new Color(0x163D2A);
    public static final Color DORADO         = new Color(0xC9A84C);
    public static final Color DORADO_OSCURO  = new Color(0x9E7A2A);
    public static final Color ROJO           = new Color(0xA93226);
    public static final Color ROJO_OSCURO    = new Color(0x7B241C);
    public static final Color VERDE_CLARO    = new Color(0x52B788);
    public static final Color VERDE_MED      = new Color(0x40916C);
    public static final Color TEXTO          = new Color(0xF5F0E8);
    public static final Color TEXTO_SEC      = new Color(0x95D5B2);
    public static final Color BORDE          = new Color(0x40916C);

    // Fuentes
    public static final Font FUENTE_TITULO   = new Font("Segoe UI", Font.BOLD, 26);
    public static final Font FUENTE_SUBTIT   = new Font("Segoe UI", Font.BOLD, 16);
    public static final Font FUENTE_LABEL    = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font FUENTE_BOTON    = new Font("Segoe UI", Font.BOLD, 14);
    public static final Font FUENTE_CAMPO    = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font FUENTE_LISTA    = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font FUENTE_STAT     = new Font("Segoe UI", Font.BOLD, 13);
    public static final Font FUENTE_VALOR    = new Font("Segoe UI", Font.BOLD, 15);

    public static JButton botonPrimario(String texto) {
        JButton btn = new JButton(texto);
        btn.setFont(FUENTE_BOTON);
        btn.setBackground(DORADO);
        btn.setForeground(FONDO_OSCURO);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) { btn.setBackground(DORADO_OSCURO); }
            public void mouseExited(java.awt.event.MouseEvent e)  { btn.setBackground(DORADO); }
        });
        return btn;
    }

    public static JButton botonPeligro(String texto) {
        JButton btn = new JButton(texto);
        btn.setFont(FUENTE_BOTON);
        btn.setBackground(ROJO);
        btn.setForeground(TEXTO);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) { btn.setBackground(ROJO_OSCURO); }
            public void mouseExited(java.awt.event.MouseEvent e)  { btn.setBackground(ROJO); }
        });
        return btn;
    }

    public static JButton botonSecundario(String texto) {
        JButton btn = new JButton(texto);
        btn.setFont(FUENTE_BOTON);
        btn.setBackground(VERDE_MED);
        btn.setForeground(TEXTO);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) { btn.setBackground(VERDE_CLARO); }
            public void mouseExited(java.awt.event.MouseEvent e)  { btn.setBackground(VERDE_MED); }
        });
        return btn;
    }

    public static JLabel labelTitulo(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(FUENTE_TITULO);
        lbl.setForeground(DORADO);
        return lbl;
    }

    public static JLabel labelSubtitulo(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(FUENTE_SUBTIT);
        lbl.setForeground(TEXTO_SEC);
        return lbl;
    }

    public static JLabel labelClave(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(FUENTE_STAT);
        lbl.setForeground(TEXTO_SEC);
        return lbl;
    }

    public static JLabel labelValor() {
        JLabel lbl = new JLabel("-");
        lbl.setFont(FUENTE_VALOR);
        lbl.setForeground(TEXTO);
        return lbl;
    }

    public static JTextField campo() {
        JTextField tf = new JTextField();
        tf.setFont(FUENTE_CAMPO);
        tf.setBackground(FONDO_INPUT);
        tf.setForeground(TEXTO);
        tf.setCaretColor(DORADO);
        tf.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDE, 1),
            BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));
        return tf;
    }

    public static JPasswordField campoClave() {
        JPasswordField pf = new JPasswordField();
        pf.setFont(FUENTE_CAMPO);
        pf.setBackground(FONDO_INPUT);
        pf.setForeground(TEXTO);
        pf.setCaretColor(DORADO);
        pf.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDE, 1),
            BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));
        return pf;
    }

    public static JList listaEstilizada() {
        JList lista = new JList();
        lista.setFont(FUENTE_LISTA);
        lista.setBackground(FONDO_OSCURO);
        lista.setForeground(TEXTO);
        lista.setSelectionBackground(VERDE_MED);
        lista.setSelectionForeground(TEXTO);
        lista.setBorder(BorderFactory.createEmptyBorder(4, 6, 4, 6));
        return lista;
    }

    public static JScrollPane scrollEstilizado(Component vista) {
        JScrollPane sp = new JScrollPane(vista);
        sp.setBackground(FONDO_OSCURO);
        sp.getViewport().setBackground(FONDO_OSCURO);
        sp.setBorder(BorderFactory.createLineBorder(BORDE, 1));
        sp.getVerticalScrollBar().setBackground(FONDO_PANEL);
        sp.getVerticalScrollBar().setForeground(VERDE_MED);
        return sp;
    }

    public static JPanel panelConTitulo(String titulo) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(FONDO_PANEL);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDE, 1),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        if (titulo != null && !titulo.isEmpty()) {
            JLabel lbl = new JLabel(titulo);
            lbl.setFont(FUENTE_STAT);
            lbl.setForeground(DORADO);
            lbl.setBorder(BorderFactory.createEmptyBorder(0, 0, 6, 0));
            panel.add(lbl, BorderLayout.NORTH);
        }
        return panel;
    }

    public static void aplicarFondoVerde(JFrame frame) {
        frame.getContentPane().setBackground(FONDO);
    }

    public static void aplicarFondoVerde(JDialog dialog) {
        dialog.getContentPane().setBackground(FONDO);
    }
}
