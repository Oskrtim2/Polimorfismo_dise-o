package gui;

import modelo.*;
import servicio.ServicioNotificaciones;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.time.format.DateTimeFormatter;

public class VentanaPrincipal extends JFrame {

    private final ServicioNotificaciones servicio = new ServicioNotificaciones();
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    private JComboBox<String> comboMedio;
    private JComboBox<TipoNotificacion> comboTipo;
    private JTextField txtDestinatario, txtCampo1, txtCampo2;
    private JTextArea txtMensaje;
    private JLabel lblCampo1, lblCampo2;

    private DefaultTableModel modeloTabla;
    private JTable tabla;
    private JLabel lblContador;

    private JTextArea txtLog;

    public VentanaPrincipal() {
        setTitle("Thinking Space University - Sistema de Notificaciones");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1050, 720);
        setMinimumSize(new Dimension(900, 650));
        setLocationRelativeTo(null);
        getContentPane().setBackground(ColoresPastel.FONDO_PRINCIPAL);
        setLayout(new BorderLayout(0, 0));

        add(crearEncabezado(), BorderLayout.NORTH);
        add(crearContenidoPrincipal(), BorderLayout.CENTER);
        add(crearBarraEstado(), BorderLayout.SOUTH);
    }

    private JPanel crearEncabezado() {
        JPanel header = new JPanel(new BorderLayout()) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, ColoresPastel.LAVANDA, getWidth(), 0, ColoresPastel.ROSA);
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
            }
        };
        header.setBorder(BorderFactory.createEmptyBorder(18, 25, 18, 25));
        header.setPreferredSize(new Dimension(0, 80));

        JLabel titulo = new JLabel("Thinking Space University");
        titulo.setFont(ColoresPastel.FUENTE_TITULO);
        titulo.setForeground(ColoresPastel.TEXTO_PRINCIPAL);
        header.add(titulo, BorderLayout.WEST);

        JLabel subtitulo = new JLabel("Sistema de Notificaciones");
        subtitulo.setFont(ColoresPastel.FUENTE_SUBTITULO);
        subtitulo.setForeground(ColoresPastel.TEXTO_SECUNDARIO);
        header.add(subtitulo, BorderLayout.EAST);

        return header;
    }

    private JPanel crearContenidoPrincipal() {
        JPanel contenido = new JPanel(new BorderLayout(12, 0));
        contenido.setOpaque(false);
        contenido.setBorder(BorderFactory.createEmptyBorder(12, 15, 10, 15));
        contenido.add(crearPanelFormulario(), BorderLayout.WEST);
        contenido.add(crearPanelDerecho(), BorderLayout.CENTER);
        return contenido;
    }

    private JPanel crearPanelFormulario() {
        JPanel card = ComponentesPastel.crearPanelTarjeta();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setPreferredSize(new Dimension(380, 0));

        JLabel tit = ComponentesPastel.crearEtiquetaSeccion("Nueva Notificacion");
        tit.setFont(ColoresPastel.FUENTE_SUBTITULO);
        tit.setAlignmentX(0);
        card.add(tit);
        card.add(Box.createVerticalStrut(10));

        card.add(label("Tipo de situacion:"));
        comboTipo = ComponentesPastel.crearComboBox(TipoNotificacion.values());
        comboTipo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        comboTipo.setAlignmentX(0);
        card.add(comboTipo);
        card.add(Box.createVerticalStrut(8));

        card.add(label("Medio de envio:"));
        String[] medios = {"Correo Electronico", "Mensaje de Texto (SMS)", "Aplicacion Movil"};
        comboMedio = ComponentesPastel.crearComboBox(medios);
        comboMedio.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        comboMedio.setAlignmentX(0);
        comboMedio.addActionListener(e -> actualizarCamposEspecificos());
        card.add(comboMedio);
        card.add(Box.createVerticalStrut(8));

        card.add(label("Destinatario:"));
        txtDestinatario = ComponentesPastel.crearCampoTexto("Nombre del destinatario");
        txtDestinatario.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        txtDestinatario.setAlignmentX(0);
        card.add(txtDestinatario);
        card.add(Box.createVerticalStrut(8));

        card.add(label("Mensaje:"));
        txtMensaje = ComponentesPastel.crearAreaTexto("Escriba el mensaje...", 3);
        JScrollPane scrollMsg = new JScrollPane(txtMensaje);
        scrollMsg.setBorder(new LineBorder(ColoresPastel.BORDE_CAMPO, 1, true));
        scrollMsg.setMaximumSize(new Dimension(Integer.MAX_VALUE, 80));
        scrollMsg.setAlignmentX(0);
        card.add(scrollMsg);
        card.add(Box.createVerticalStrut(8));

        card.add(ComponentesPastel.crearSeparador());
        card.add(Box.createVerticalStrut(8));

        JLabel secEsp = ComponentesPastel.crearEtiquetaSeccion("Informacion del medio");
        secEsp.setAlignmentX(0);
        card.add(secEsp);
        card.add(Box.createVerticalStrut(4));

        lblCampo1 = label("Correo destino:");
        card.add(lblCampo1);
        txtCampo1 = ComponentesPastel.crearCampoTexto("usuario@universidad.edu");
        txtCampo1.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        txtCampo1.setAlignmentX(0);
        card.add(txtCampo1);
        card.add(Box.createVerticalStrut(6));

        lblCampo2 = label("Asunto:");
        card.add(lblCampo2);
        txtCampo2 = ComponentesPastel.crearCampoTexto("Asunto del correo");
        txtCampo2.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        txtCampo2.setAlignmentX(0);
        card.add(txtCampo2);
        card.add(Box.createVerticalStrut(12));

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        panelBotones.setOpaque(false);
        panelBotones.setAlignmentX(0);
        panelBotones.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));

        JButton btnEnviar = ComponentesPastel.crearBoton("Enviar", ColoresPastel.BOTON_ENVIAR, ColoresPastel.BOTON_ENVIAR_HOVER);
        btnEnviar.addActionListener(e -> enviarNotificacion());

        JButton btnLimpiar = ComponentesPastel.crearBoton("Limpiar", ColoresPastel.BOTON_LIMPIAR, ColoresPastel.BOTON_LIMPIAR_HOVER);
        btnLimpiar.addActionListener(e -> limpiarFormulario());

        panelBotones.add(btnEnviar);
        panelBotones.add(btnLimpiar);
        card.add(panelBotones);

        return card;
    }

    private JPanel crearPanelDerecho() {
        JPanel panel = new JPanel(new BorderLayout(0, 10));
        panel.setOpaque(false);
        panel.add(crearPanelHistorial(), BorderLayout.CENTER);
        panel.add(crearPanelLog(), BorderLayout.SOUTH);
        return panel;
    }

    private JPanel crearPanelHistorial() {
        JPanel card = ComponentesPastel.crearPanelTarjeta();
        card.setLayout(new BorderLayout(0, 8));

        JPanel headerHist = new JPanel(new BorderLayout());
        headerHist.setOpaque(false);
        JLabel tit = ComponentesPastel.crearEtiquetaSeccion("Historial de Notificaciones");
        tit.setFont(ColoresPastel.FUENTE_SUBTITULO);
        headerHist.add(tit, BorderLayout.WEST);
        lblContador = ComponentesPastel.crearEtiqueta("0 enviadas");
        lblContador.setForeground(ColoresPastel.TEXTO_SECUNDARIO);
        headerHist.add(lblContador, BorderLayout.EAST);
        card.add(headerHist, BorderLayout.NORTH);

        String[] columnas = {"Codigo", "Medio", "Tipo", "Destinatario", "Estado", "Fecha"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };

        tabla = new JTable(modeloTabla);
        tabla.setFont(ColoresPastel.FUENTE_TABLA);
        tabla.setRowHeight(32);
        tabla.setShowGrid(false);
        tabla.setIntercellSpacing(new Dimension(0, 0));
        tabla.setSelectionBackground(ColoresPastel.LAVANDA_CLARO);
        tabla.setSelectionForeground(ColoresPastel.TEXTO_PRINCIPAL);
        tabla.setFillsViewportHeight(true);
        tabla.setBackground(Color.WHITE);

        JTableHeader header = tabla.getTableHeader();
        header.setFont(ColoresPastel.FUENTE_TABLA_HEADER);
        header.setBackground(ColoresPastel.FONDO_SIDEBAR);
        header.setForeground(ColoresPastel.TEXTO_PRINCIPAL);
        header.setBorder(new LineBorder(ColoresPastel.BORDE_SUAVE));
        header.setPreferredSize(new Dimension(0, 35));

        tabla.getColumnModel().getColumn(0).setPreferredWidth(70);
        tabla.getColumnModel().getColumn(1).setPreferredWidth(120);
        tabla.getColumnModel().getColumn(2).setPreferredWidth(160);
        tabla.getColumnModel().getColumn(3).setPreferredWidth(110);
        tabla.getColumnModel().getColumn(4).setPreferredWidth(70);
        tabla.getColumnModel().getColumn(5).setPreferredWidth(130);

        tabla.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            public Component getTableCellRendererComponent(JTable t, Object val,
                    boolean sel, boolean foc, int row, int col) {
                super.getTableCellRendererComponent(t, val, sel, foc, row, col);
                setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));
                setFont(ColoresPastel.FUENTE_TABLA);
                if (!sel) {
                    setBackground(row % 2 == 0 ? Color.WHITE : new Color(248, 244, 252));
                }
                if (val != null && val.toString().equals("Enviada")) {
                    setForeground(new Color(80, 150, 100));
                } else {
                    setForeground(ColoresPastel.TEXTO_PRINCIPAL);
                }
                return this;
            }
        });

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(new LineBorder(ColoresPastel.BORDE_SUAVE, 1, true));
        scroll.getViewport().setBackground(Color.WHITE);
        card.add(scroll, BorderLayout.CENTER);

        return card;
    }

    private JPanel crearPanelLog() {
        JPanel card = ComponentesPastel.crearPanelTarjeta();
        card.setLayout(new BorderLayout(0, 6));
        card.setPreferredSize(new Dimension(0, 150));

        JLabel tit = ComponentesPastel.crearEtiquetaSeccion("Registro de Actividad");
        card.add(tit, BorderLayout.NORTH);

        txtLog = new JTextArea();
        txtLog.setEditable(false);
        txtLog.setFont(new Font("Consolas", Font.PLAIN, 12));
        txtLog.setForeground(ColoresPastel.TEXTO_PRINCIPAL);
        txtLog.setBackground(new Color(252, 249, 255));
        txtLog.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));

        JScrollPane scroll = new JScrollPane(txtLog);
        scroll.setBorder(new LineBorder(ColoresPastel.BORDE_SUAVE, 1, true));
        card.add(scroll, BorderLayout.CENTER);

        return card;
    }

    private JPanel crearBarraEstado() {
        JPanel barra = new JPanel(new BorderLayout());
        barra.setBackground(ColoresPastel.FONDO_SIDEBAR);
        barra.setBorder(BorderFactory.createEmptyBorder(6, 15, 6, 15));
        barra.setPreferredSize(new Dimension(0, 30));

        JLabel estado = new JLabel("Thinking Space University - Sistema listo");
        estado.setFont(ColoresPastel.FUENTE_PEQUENA);
        estado.setForeground(ColoresPastel.TEXTO_SECUNDARIO);
        barra.add(estado, BorderLayout.WEST);

        return barra;
    }

    private JLabel label(String texto) {
        JLabel l = ComponentesPastel.crearEtiqueta(texto);
        l.setAlignmentX(0);
        l.setBorder(BorderFactory.createEmptyBorder(0, 2, 3, 0));
        return l;
    }

    private void actualizarCamposEspecificos() {
        int idx = comboMedio.getSelectedIndex();
        switch (idx) {
            case 0:
                lblCampo1.setText("Correo destino:");
                lblCampo2.setText("Asunto:");
                break;
            case 1:
                lblCampo1.setText("Numero de telefono:");
                lblCampo2.setText("Operadora:");
                break;
            case 2:
                lblCampo1.setText("ID del dispositivo:");
                lblCampo2.setText("Plataforma (Android/iOS):");
                break;
        }
        txtCampo1.setText("");
        txtCampo2.setText("");
    }

    private void enviarNotificacion() {
        String dest = txtDestinatario.getText().trim();
        String msg = txtMensaje.getText().trim();
        String c1 = txtCampo1.getText().trim();
        String c2 = txtCampo2.getText().trim();

        if (dest.isEmpty() || msg.isEmpty() || c1.isEmpty() || c2.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor complete todos los campos.",
                    "Campos incompletos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        TipoNotificacion tipo = (TipoNotificacion) comboTipo.getSelectedItem();
        Notificacion notif;
        int medio = comboMedio.getSelectedIndex();

        switch (medio) {
            case 0: notif = new NotificacionCorreo(dest, msg, tipo, c1, c2); break;
            case 1: notif = new NotificacionSMS(dest, msg, tipo, c1, c2); break;
            case 2: notif = new NotificacionApp(dest, msg, tipo, c1, c2); break;
            default: return;
        }

        servicio.enviarNotificacion(notif);

        String logEntry = String.format("[%s] %s enviada a %s por %s\n",
                notif.getFechaEnvio() != null ? notif.getFechaEnvio().format(FMT) : "---",
                notif.getCodigo(), dest, notif.getMedioEnvio());
        txtLog.append(logEntry);
        txtLog.setCaretPosition(txtLog.getDocument().getLength());

        modeloTabla.addRow(new Object[]{
                notif.getCodigo(), notif.getMedioEnvio(), tipo.getDescripcion(),
                dest, notif.getEstado().getDescripcion(),
                notif.getFechaEnvio() != null ? notif.getFechaEnvio().format(FMT) : "---"
        });

        lblContador.setText(servicio.getHistorial().size() + " enviadas");
        limpiarFormulario();

        JOptionPane.showMessageDialog(this,
                "Notificacion " + notif.getCodigo() + " enviada exitosamente por " + notif.getMedioEnvio(),
                "Envio exitoso", JOptionPane.INFORMATION_MESSAGE);
    }

    private void limpiarFormulario() {
        txtDestinatario.setText("");
        txtMensaje.setText("");
        txtCampo1.setText("");
        txtCampo2.setText("");
    }
}
