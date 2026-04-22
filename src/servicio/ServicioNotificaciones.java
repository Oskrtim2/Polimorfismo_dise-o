package servicio;

import modelo.Notificacion;
import java.util.ArrayList;
import java.util.List;

public class ServicioNotificaciones {

    private final List<Notificacion> historial;

    public ServicioNotificaciones() {
        this.historial = new ArrayList<>();
    }

    public void enviarNotificacion(Notificacion notificacion) {
        notificacion.enviar();
        historial.add(notificacion);
    }

    public void enviarMultiples(List<Notificacion> notificaciones) {
        for (Notificacion notificacion : notificaciones) {
            enviarNotificacion(notificacion);
        }
    }

    public void mostrarHistorial() {
        if (historial.isEmpty()) {
            System.out.println("No hay notificaciones en el historial.");
            return;
        }
        for (Notificacion n : historial) {
            System.out.println(n);
        }
        System.out.println("Total de notificaciones: " + historial.size());
    }

    public List<Notificacion> getHistorial() {
        return new ArrayList<>(historial);
    }
}
