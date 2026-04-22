package modelo;

public class NotificacionApp extends Notificacion {

    private String idDispositivo;
    private String plataforma;

    public NotificacionApp(String destinatario, String mensaje,
                            TipoNotificacion tipo,
                            String idDispositivo, String plataforma) {
        super(destinatario, mensaje, tipo);
        this.idDispositivo = idDispositivo;
        this.plataforma = plataforma;
    }

    @Override
    public void enviar() {
        System.out.println("Enviando notificacion a la aplicacion movil...");
        System.out.println("   Dispositivo: " + idDispositivo);
        System.out.println("   Plataforma: " + plataforma);
        System.out.println("   Mensaje: " + getMensaje());
        registrarEnvioExitoso();
        System.out.println("   Notificacion push enviada exitosamente.\n");
    }

    @Override
    public String getMedioEnvio() {
        return "Aplicacion Movil (Push)";
    }

    @Override
    public String getInformacionAdicional() {
        return "Dispositivo: " + idDispositivo + " | Plataforma: " + plataforma;
    }

    public String getIdDispositivo() {
        return idDispositivo;
    }

    public void setIdDispositivo(String idDispositivo) {
        this.idDispositivo = idDispositivo;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }
}
