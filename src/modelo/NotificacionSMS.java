package modelo;

public class NotificacionSMS extends Notificacion {

    private String numeroTelefono;
    private String operadora;

    public NotificacionSMS(String destinatario, String mensaje,
                            TipoNotificacion tipo,
                            String numeroTelefono, String operadora) {
        super(destinatario, mensaje, tipo);
        this.numeroTelefono = numeroTelefono;
        this.operadora = operadora;
    }

    @Override
    public void enviar() {
        System.out.println("Enviando mensaje de texto SMS...");
        System.out.println("   Numero: " + numeroTelefono);
        System.out.println("   Operadora: " + operadora);
        System.out.println("   Mensaje: " + getMensaje());
        registrarEnvioExitoso();
        System.out.println("   SMS enviado exitosamente.\n");
    }

    @Override
    public String getMedioEnvio() {
        return "Mensaje de Texto (SMS)";
    }

    @Override
    public String getInformacionAdicional() {
        return "Tel: " + numeroTelefono + " | Operadora: " + operadora;
    }

    public String getNumeroTelefono() {
        return numeroTelefono;
    }

    public void setNumeroTelefono(String numeroTelefono) {
        this.numeroTelefono = numeroTelefono;
    }

    public String getOperadora() {
        return operadora;
    }

    public void setOperadora(String operadora) {
        this.operadora = operadora;
    }
}
