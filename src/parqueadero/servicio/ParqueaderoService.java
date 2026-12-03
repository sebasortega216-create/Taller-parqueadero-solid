package parqueadero.servicio;

import java.time.LocalDateTime;

import parqueadero.modelo.Bicicleta;
import parqueadero.modelo.Cliente;
import parqueadero.modelo.ClienteMensualidad;
import parqueadero.modelo.Registro;
import parqueadero.modelo.Vehiculo;
import parqueadero.notificacion.NotificadorCorreo;
import parqueadero.notificacion.ServicioNotificaciones;
import parqueadero.repositorio.RepositorioMemoria;

public class ParqueaderoService {

    private RepositorioMemoria repositorio = new RepositorioMemoria();
    private NotificadorCorreo notificador = new NotificadorCorreo();
    private CalculadorTarifa calculadorTarifa = new CalculadorTarifa();
    private Caja caja = new Caja();
    private ImpresoraTiquetes impresora = new ImpresoraTiquetes();
    private GeneradorReporte generadorReporte = new GeneradorReporte();
    private ServicioNotificaciones notificaciones = new ServicioNotificaciones(notificador);

    public void registrarEntrada(Vehiculo vehiculo, Cliente cliente, LocalDateTime hora) {
        String identificador;
        if (vehiculo instanceof Bicicleta) {
            identificador = ((Bicicleta) vehiculo).getCodigoFicha();
        } else {
            identificador = vehiculo.getPlaca();
        }

        int cupos;
        switch (vehiculo.getTipo()) {
            case "CARRO":
                cupos = 2;
                break;
            case "MOTO":
                cupos = 3;
                break;
            case "BICICLETA":
                cupos = 5;
                break;
            default:
                System.out.println("Tipo de vehiculo no soportado: " + vehiculo.getTipo());
                return;
        }

        if (repositorio.contarActivosPorTipo(vehiculo.getTipo()) >= cupos) {
            System.out.println("No hay cupo para " + vehiculo.getTipo() + " (" + identificador + ")");
            System.out.println();
            return;
        }

        Registro registro = new Registro();
        registro.identificador = identificador;
        registro.tipo = vehiculo.getTipo();
        registro.cliente = cliente;
        registro.horaEntrada = hora;
        registro.activo = true;
        repositorio.guardar(registro);

        impresora.imprimirEntrada(vehiculo.getTipo(), identificador, cliente.getNombre(), hora);
    }

    public void registrarSalida(String identificador, LocalDateTime hora, String medioPago) {
        Registro registro = repositorio.buscarActivo(identificador);
        if (registro == null) {
            System.out.println("No se encontro el vehiculo " + identificador);
            System.out.println();
            return;
        }

        long horas = calculadorTarifa.horas(registro.horaEntrada, hora);
        double valor = calculadorTarifa.calcular(registro.tipo, horas, registro.cliente);

        ResultadoPago pago = caja.registrar(medioPago, valor);
        if (!pago.valido()) {
            return;
        }

        boolean mensualidad = registro.cliente instanceof ClienteMensualidad;
        if (!mensualidad) {
            registro.cliente.pagar(pago.valorFinal());
        }

        registro.horaSalida = hora;
        registro.valor = pago.valorFinal();
        registro.medioPago = medioPago;
        registro.activo = false;

        impresora.imprimirSalida(registro.tipo, registro.identificador, registro.cliente.getNombre(),
                registro.horaEntrada, hora, horas, pago.valorFinal(), medioPago, pago.referencia(), mensualidad);

        notificaciones.notificarSalida(registro.cliente, registro.identificador, hora);
        System.out.println();
    }

    public void cerrarCaja() {
        caja.cerrar();
    }

    public void generarReporteMensual() {
        generadorReporte.generar(repositorio.listar());
    }

    public void enviarCorreoPromocional(String mensaje) {
        notificaciones.promocion(repositorio.listar(), mensaje);
    }
}
