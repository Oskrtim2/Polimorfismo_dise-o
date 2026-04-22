package modelo;

public enum TipoNotificacion {
    PUBLICACION_CALIFICACIONES("Publicación de calificaciones"),
    RECORDATORIO_PAGO_MATRICULA("Recordatorio de pago de matrícula"),
    AVISO_CANCELACION_CLASE("Aviso de cancelación de clase"),
    CONFIRMACION_INSCRIPCION_EVENTO("Confirmación de inscripción a evento académico");

    private final String descripcion;

    TipoNotificacion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    @Override
    public String toString() {
        return descripcion;
    }
}
