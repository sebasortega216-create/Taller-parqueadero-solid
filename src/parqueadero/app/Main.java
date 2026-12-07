package parqueadero.app;

import java.time.LocalDateTime;
import java.util.Arrays;

import parqueadero.modelo.Bicicleta;
import parqueadero.modelo.Camioneta;
import parqueadero.modelo.Carro;
import parqueadero.modelo.Cliente;
import parqueadero.modelo.ClienteMensualidad;
import parqueadero.modelo.Moto;
import parqueadero.notificacion.Notificador;
import parqueadero.notificacion.NotificadorCorreo;
import parqueadero.notificacion.ServicioNotificaciones;
import parqueadero.repositorio.RepositorioMemoria;
import parqueadero.repositorio.RepositorioVehiculos;
import parqueadero.roles.Administrador;
import parqueadero.roles.Taquillero;
import parqueadero.servicio.Caja;
import parqueadero.servicio.CalculadorTarifa;
import parqueadero.servicio.GeneradorReporte;
import parqueadero.servicio.ImpresoraTiquetes;
import parqueadero.servicio.PagoDaviplata;
import parqueadero.servicio.PagoEfectivo;
import parqueadero.servicio.PagoNequi;
import parqueadero.servicio.PagoTarjeta;
import parqueadero.servicio.ParqueaderoService;

public class Main {

    public static void main(String[] args) {
        RepositorioVehiculos repositorio = new RepositorioMemoria();
        Notificador notificador = new NotificadorCorreo();
        CalculadorTarifa calculadorTarifa = new CalculadorTarifa();
        Caja caja = new Caja(Arrays.asList(new PagoEfectivo(), new PagoTarjeta(), new PagoNequi(), new PagoDaviplata()));
        ImpresoraTiquetes impresora = new ImpresoraTiquetes();
        GeneradorReporte generadorReporte = new GeneradorReporte(Arrays.asList("Carros", "Motos", "Bicicletas", "Camionetas"));
        ServicioNotificaciones notificaciones = new ServicioNotificaciones(notificador);
        ParqueaderoService servicio = new ParqueaderoService(repositorio, calculadorTarifa, caja, impresora,
                generadorReporte, notificaciones);
        Taquillero taquillero = new Taquillero("Pedro", servicio);
        Administrador administrador = new Administrador("Laura", servicio);

        Cliente ana = new Cliente("Ana Gomez", "ana@correo.com", false);
        Cliente luis = new Cliente("Luis Rios", null, true);
        Cliente marta = new ClienteMensualidad("Marta Lopez", "marta@correo.com");
        Cliente jorge = new Cliente("Jorge Perez", null, false);

        taquillero.registrarEntrada(new Carro("ABC123"), ana, LocalDateTime.of(2026, 11, 27, 8, 0));
        taquillero.registrarEntrada(new Moto("XYZ98F"), luis, LocalDateTime.of(2026, 11, 27, 8, 15));
        taquillero.registrarEntrada(new Bicicleta("B-07"), luis, LocalDateTime.of(2026, 11, 27, 8, 30));
        taquillero.registrarEntrada(new Carro("DEF456"), marta, LocalDateTime.of(2026, 11, 27, 9, 0));
        taquillero.registrarEntrada(new Carro("GHI789"), jorge, LocalDateTime.of(2026, 11, 27, 9, 10));
        taquillero.registrarEntrada(new Camioneta("JKL321"), jorge, LocalDateTime.of(2026, 11, 27, 13, 0));

        taquillero.registrarSalida("ABC123", LocalDateTime.of(2026, 11, 27, 10, 20), "EFECTIVO");
        taquillero.registrarSalida("XYZ98F", LocalDateTime.of(2026, 11, 27, 9, 0), "NEQUI");
        taquillero.registrarSalida("B-07", LocalDateTime.of(2026, 11, 27, 12, 0), "TARJETA");
        taquillero.registrarSalida("DEF456", LocalDateTime.of(2026, 11, 27, 17, 0), "EFECTIVO");
        taquillero.registrarSalida("JKL321", LocalDateTime.of(2026, 11, 27, 15, 30), "DAVIPLATA");
        taquillero.registrarSalida("ZZZ000", LocalDateTime.of(2026, 11, 27, 17, 5), "EFECTIVO");

        administrador.cerrarCaja();
        administrador.generarReporteMensual();
        administrador.enviarCorreoPromocional("Este fin de semana la primera hora es gratis.");
    }
}
