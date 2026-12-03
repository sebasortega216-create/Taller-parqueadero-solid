package parqueadero.servicio;

import java.time.Duration;
import java.time.LocalDateTime;

import parqueadero.modelo.Cliente;
import parqueadero.modelo.ClienteMensualidad;

public class CalculadorTarifa {

    public long horas(LocalDateTime entrada, LocalDateTime salida) {
        long minutos = Duration.between(entrada, salida).toMinutes();
        long horas = minutos / 60;
        if (minutos % 60 != 0) {
            horas = horas + 1;
        }
        return horas;
    }

    public double calcular(String tipo, long horas, Cliente cliente) {
        double valor;
        if (tipo.equals("CARRO")) {
            valor = horas * 4000;
        } else if (tipo.equals("MOTO")) {
            valor = horas * 2000;
        } else if (tipo.equals("BICICLETA")) {
            valor = horas * 500;
        } else {
            valor = 0;
        }

        if (cliente.isEstudiante()) {
            valor = valor - (valor * 0.10);
        }

        if (cliente instanceof ClienteMensualidad) {
            valor = 0;
        }

        return valor;
    }
}
