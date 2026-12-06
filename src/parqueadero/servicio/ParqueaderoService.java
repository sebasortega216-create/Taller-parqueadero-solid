package parqueadero.servicio;

import java.time.LocalDateTime;

import parqueadero.modelo.Cliente;
import parqueadero.modelo.Registro;
import parqueadero.modelo.Vehiculo;
import parqueadero.notificacion.ServicioNotificaciones;
import parqueadero.repositorio.RepositorioVehiculos;

public class ParqueaderoService {

    private RepositorioVehiculos repositorio;
    private CalculadorTarifa calculadorTarifa;
    private Caja caja;
    private ImpresoraTiquetes impresora;
    private GeneradorReporte generadorReporte;
    private ServicioNotificaciones notificaciones;

    public ParqueaderoService(RepositorioVehiculos repositorio, CalculadorTarifa calculadorTarifa, Caja caja,
            ImpresoraTiquetes impresora, GeneradorReporte generadorReporte, ServicioNotificaciones notificaciones) {
        this.repositorio = repositorio;
        this.calculadorTarifa = calculadorTarifa;
        this.caja = caja;
        this.impresora = impresora;
        this.generadorReporte = generadorReporte;
        this.notificaciones = notificaciones;
    }

    public void registrarEntrada(Vehiculo vehiculo, Cliente cliente, LocalDateTime hora) {
        String identificador = vehiculo.getIdentificador();

        if (repositorio.contarActivosPorTipo(vehiculo.getTipo()) >= vehiculo.getCupos()) {
            System.out.println("No hay cupo para " + vehiculo.getTipo() + " (" + identificador + ")");
            System.out.println();
            return;
        }

        Registro registro = new Registro();
        registro.identificador = identificador;
        registro.tipo = vehiculo.getTipo();
        registro.nombrePlural = vehiculo.getNombrePlural();
        registro.tarifaPorHora = vehiculo.getTarifaPorHora();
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
        double valor = calculadorTarifa.calcular(registro.tarifaPorHora, horas, registro.cliente);

        ResultadoPago pago = caja.registrar(medioPago, valor);
        if (!pago.valido()) {
            return;
        }

        boolean mensualidad = registro.cliente.esMensualidad();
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
