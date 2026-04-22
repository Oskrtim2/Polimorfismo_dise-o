package modelo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public abstract class Notificacion {

    private static int contadorCodigo = 1;
    private static final DateTimeFormatter FORMATO_FECHA =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    private final String codigo;
    private String destinatario;
    private String mensaje;
    private LocalDateTime fechaEnvio;
    private EstadoNotificacion estado;
    private TipoNotificacion tipo;

    public Notificacion(String destinatario, String mensaje, TipoNotificacion tipo) {
        this.codigo = generarCodigo();
        this.destinatario = destinatario;
        this.mensaje = mensaje;
        this.tipo = tipo;
        this.estado = EstadoNotificacion.PENDIENTE;
        this.fechaEnvio = null;
    }

    private synchronized String generarCodigo() {
        return String.format("NOT-%04d", contadorCodigo++);
    }

    public abstract void enviar();

    public abstract String getMedioEnvio();

    public abstract String getInformacionAdicional();

    public String getCodigo() {
        return codigo;
    }

    public String getDestinatario() {
        return destinatario;
    }

    public void setDestinatario(String destinatario) {
        this.destinatario = destinatario;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public LocalDateTime getFechaEnvio() {
        return fechaEnvio;
    }

    protected void setFechaEnvio(LocalDateTime fechaEnvio) {
        this.fechaEnvio = fechaEnvio;
    }

    public EstadoNotificacion getEstado() {
        return estado;
    }

    protected void setEstado(EstadoNotificacion estado) {
        this.estado = estado;
    }

    public TipoNotificacion getTipo() {
        return tipo;
    }

    public void setTipo(TipoNotificacion tipo) {
        this.tipo = tipo;
    }

    protected void registrarEnvioExitoso() {
        this.fechaEnvio = LocalDateTime.now();
        this.estado = EstadoNotificacion.ENVIADA;
    }

    protected void registrarEnvioFallido() {
        this.estado = EstadoNotificacion.FALLIDA;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Codigo: ").append(codigo);
        sb.append(" | Medio: ").append(getMedioEnvio());
        sb.append(" | Tipo: ").append(tipo);
        sb.append(" | Destinatario: ").append(destinatario);
        sb.append(" | Estado: ").append(estado);
        sb.append(" | Fecha: ").append(
                fechaEnvio != null ? fechaEnvio.format(FORMATO_FECHA) : "Sin enviar");
        return sb.toString();
    }
}
