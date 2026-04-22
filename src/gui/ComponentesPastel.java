package gui;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;

public final class ComponentesPastel {

    private ComponentesPastel() {}

    public static JButton crearBoton(String texto, Color colorBase, Color colorHover) {
        JButton boton = new JButton(texto) {
            private boolean hover = false;
            {
                setOpaque(false);
                setContentAreaFilled(false);
                setBorderPainted(false);
                setFocusPainted(false);
                setCursor(new Cursor(Cursor.HAND_CURSOR));
                setFont(ColoresPastel.FUENTE_BOTON);
                setForeground(ColoresPastel.TEXTO_PRINCIPAL);
                addMouseListener(new MouseAdapter() {
                    public void mouseEntered(MouseEvent e) { hover = true; repaint(); }
                    public void mouseExited(MouseEvent e) { hover = false; repaint(); }
                });
            }
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color color = hover ? colorHover : colorBase;
                g2.setColor(color);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 20, 20));
                g2.setColor(color.darker());
                g2.setStroke(new BasicStroke(1f));
                g2.draw(new RoundRectangle2D.Float(0.5f, 0.5f, getWidth()-1, getHeight()-1, 20, 20));
                g2.dispose();
                super.paintComponent(g);
            }
        };
        boton.setPreferredSize(new Dimension(180, 40));
        return boton;
    }

    public static JTextField crearCampoTexto(String placeholder) {
        JTextField campo = new JTextField() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (getText().isEmpty() && !hasFocus()) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_LCD_HRGB);
                    g2.setColor(ColoresPastel.TEXTO_PLACEHOLDER);
                    g2.setFont(getFont().deriveFont(Font.ITALIC));
                    g2.drawString(placeholder, getInsets().left + 2, getHeight() / 2 + 5);
                    g2.dispose();
                }
            }
        };
        campo.setFont(ColoresPastel.FUENTE_NORMAL);
        campo.setForeground(ColoresPastel.TEXTO_PRINCIPAL);
        campo.setBackground(Color.WHITE);
        campo.setCaretColor(ColoresPastel.LAVANDA_OSCURO);
        campo.setBorder(BorderFactory.createCompoundBorder(new LineBorder(ColoresPastel.BORDE_CAMPO, 1, true), BorderFactory.createEmptyBorder(8, 12, 8, 12)));
        campo.setPreferredSize(new Dimension(250, 38));
        campo.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                campo.setBorder(BorderFactory.createCompoundBorder(new LineBorder(ColoresPastel.LAVANDA, 2, true), BorderFactory.createEmptyBorder(7, 11, 7, 11)));
                campo.repaint();
            }
            public void focusLost(FocusEvent e) {
                campo.setBorder(BorderFactory.createCompoundBorder(new LineBorder(ColoresPastel.BORDE_CAMPO, 1, true), BorderFactory.createEmptyBorder(8, 12, 8, 12)));
                campo.repaint();
            }
        });
        return campo;
    }

    public static JTextArea crearAreaTexto(String placeholder, int filas) {
        JTextArea area = new JTextArea(filas, 20) {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (getText().isEmpty() && !hasFocus()) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_LCD_HRGB);
                    g2.setColor(ColoresPastel.TEXTO_PLACEHOLDER);
                    g2.setFont(getFont().deriveFont(Font.ITALIC));
                    g2.drawString(placeholder, getInsets().left + 2, 22);
                    g2.dispose();
                }
            }
        };
        area.setFont(ColoresPastel.FUENTE_NORMAL);
        area.setForeground(ColoresPastel.TEXTO_PRINCIPAL);
        area.setBackground(Color.WHITE);
        area.setCaretColor(ColoresPastel.LAVANDA_OSCURO);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        return area;
    }

    public static <T> JComboBox<T> crearComboBox(T[] items) {
        JComboBox<T> combo = new JComboBox<>(items);
        combo.setFont(ColoresPastel.FUENTE_NORMAL);
        combo.setForeground(ColoresPastel.TEXTO_PRINCIPAL);
        combo.setBackground(Color.WHITE);
        combo.setBorder(BorderFactory.createCompoundBorder(new LineBorder(ColoresPastel.BORDE_CAMPO, 1, true), BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        combo.setPreferredSize(new Dimension(250, 38));
        combo.setCursor(new Cursor(Cursor.HAND_CURSOR));
        combo.setRenderer(new DefaultListCellRenderer() {
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                setFont(ColoresPastel.FUENTE_NORMAL);
                setBorder(BorderFactory.createEmptyBorder(6, 10, 6, 10));
                setBackground(isSelected ? ColoresPastel.LAVANDA_CLARO : Color.WHITE);
                setForeground(ColoresPastel.TEXTO_PRINCIPAL);
                return this;
            }
        });
        return combo;
    }

    public static JLabel crearEtiqueta(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(ColoresPastel.FUENTE_NORMAL);
        label.setForeground(ColoresPastel.TEXTO_PRINCIPAL);
        return label;
    }

    public static JLabel crearEtiquetaSeccion(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(ColoresPastel.FUENTE_SECCION);
        label.setForeground(ColoresPastel.LAVANDA_OSCURO);
        label.setBorder(BorderFactory.createEmptyBorder(5, 0, 8, 0));
        return label;
    }

    public static JPanel crearPanelTarjeta() {
        JPanel panel = new JPanel() {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(0, 0, 0, 15));
                g2.fill(new RoundRectangle2D.Float(3, 3, getWidth()-4, getHeight()-4, 18, 18));
                g2.setColor(ColoresPastel.FONDO_TARJETA);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth()-4, getHeight()-4, 18, 18));
                g2.setColor(ColoresPastel.BORDE_SUAVE);
                g2.setStroke(new BasicStroke(1f));
                g2.draw(new RoundRectangle2D.Float(0.5f, 0.5f, getWidth()-5, getHeight()-5, 18, 18));
                g2.dispose();
            }
        };
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        return panel;
    }

    public static JSeparator crearSeparador() {
        JSeparator sep = new JSeparator();
        sep.setForeground(ColoresPastel.BORDE_SUAVE);
        sep.setBackground(ColoresPastel.FONDO_PRINCIPAL);
        return sep;
    }
}
