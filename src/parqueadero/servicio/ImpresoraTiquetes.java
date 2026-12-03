package parqueadero.servicio;

import java.time.LocalDateTime;

public class ImpresoraTiquetes {

    public void imprimirEntrada(String tipo, String identificador, String nombreCliente, LocalDateTime hora) {
        System.out.println("==============================");
        System.out.println("     PARQUEADERO EL PARQUE");
        System.out.println("      TIQUETE DE ENTRADA");
        System.out.println("==============================");
        System.out.println("Vehiculo: " + tipo + " " + identificador);
        System.out.println("Cliente:  " + nombreCliente);
        System.out.println("Entrada:  " + hora.toLocalTime());
        System.out.println("==============================");
        System.out.println();
    }

    public void imprimirSalida(String tipo, String identificador, String nombreCliente,
            LocalDateTime horaEntrada, LocalDateTime horaSalida, long horas, double valor,
            String medioPago, String referencia, boolean mensualidad) {
        System.out.println("==============================");
        System.out.println("     PARQUEADERO EL PARQUE");
        System.out.println("      TIQUETE DE SALIDA");
        System.out.println("==============================");
        System.out.println("Vehiculo: " + tipo + " " + identificador);
        System.out.println("Cliente:  " + nombreCliente);
        System.out.println("Entrada:  " + horaEntrada.toLocalTime());
        System.out.println("Salida:   " + horaSalida.toLocalTime());
        System.out.println("Tiempo:   " + horas + " h");
        if (mensualidad) {
            System.out.println("Valor:    Mensualidad");
        } else {
            System.out.println("Valor:    " + FormatoDinero.monto(valor));
        }
        System.out.println("Pago:     " + medioPago);
        if (!referencia.equals("")) {
            System.out.println("Ref.:     " + referencia);
        }
        System.out.println("==============================");
    }
}
