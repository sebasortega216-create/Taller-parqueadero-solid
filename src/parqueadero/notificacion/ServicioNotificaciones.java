package parqueadero.notificacion;

import java.time.LocalDateTime;
import java.util.List;

import parqueadero.modelo.Cliente;
import parqueadero.modelo.Registro;

public class ServicioNotificaciones {

    private NotificadorCorreo notificador;

    public ServicioNotificaciones(NotificadorCorreo notificador) {
        this.notificador = notificador;
    }

    public void notificarSalida(Cliente cliente, String identificador, LocalDateTime hora) {
        if (cliente.getCorreo() != null) {
            notificador.enviar(cliente.getCorreo(), "Salida registrada",
                    "Su vehiculo " + identificador + " salio a las " + hora.toLocalTime() + ".");
        }
    }

    public void promocion(List<Registro> registros, String mensaje) {
        for (Registro r : registros) {
            if (r.cliente.getCorreo() != null) {
                notificador.enviar(r.cliente.getCorreo(), "Promocion", mensaje);
            }
        }
        System.out.println();
    }
}
