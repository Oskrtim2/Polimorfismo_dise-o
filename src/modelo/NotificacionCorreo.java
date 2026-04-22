package modelo;

public class NotificacionCorreo extends Notificacion {

    private String correoDestino;
    private String asunto;

    public NotificacionCorreo(String destinatario, String mensaje,
                               TipoNotificacion tipo,
                               String correoDestino, String asunto) {
        super(destinatario, mensaje, tipo);
        this.correoDestino = correoDestino;
        this.asunto = asunto;
    }

    @Override
    public void enviar() {
        System.out.println("Enviando correo electronico...");
        System.out.println("   Para: " + correoDestino);
        System.out.println("   Asunto: " + asunto);
        System.out.println("   Mensaje: " + getMensaje());
        registrarEnvioExitoso();
        System.out.println("   Correo enviado exitosamente.\n");
    }

    @Override
    public String getMedioEnvio() {
        return "Correo Electronico";
    }

    @Override
    public String getInformacionAdicional() {
        return "Correo: " + correoDestino + " | Asunto: " + asunto;
    }

    public String getCorreoDestino() {
        return correoDestino;
    }

    public void setCorreoDestino(String correoDestino) {
        this.correoDestino = correoDestino;
    }

    public String getAsunto() {
        return asunto;
    }

    public void setAsunto(String asunto) {
        this.asunto = asunto;
    }
}
