package parqueadero.servicio;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Caja {

    private List<MedioPago> mediosEnOrden = new ArrayList<>();
    private Map<String, MedioPago> mediosPorNombre = new LinkedHashMap<>();

    public Caja(List<MedioPago> medios) {
        for (MedioPago medioPago : medios) {
            mediosEnOrden.add(medioPago);
            mediosPorNombre.put(medioPago.nombre(), medioPago);
        }
    }

    public ResultadoPago registrar(String nombreMedio, double valor) {
        MedioPago medioPago = mediosPorNombre.get(nombreMedio);
        if (medioPago == null) {
            System.out.println("Medio de pago no valido: " + nombreMedio);
            System.out.println();
            return new ResultadoPago(valor, "", false);
        }
        return medioPago.cobrar(valor);
    }

    public void cerrar() {
        double total = 0;
        for (MedioPago medioPago : mediosEnOrden) {
            total = total + medioPago.getTotal();
        }
        System.out.println("======= CIERRE DE CAJA =======");
        for (MedioPago medioPago : mediosEnOrden) {
            System.out.println(medioPago.etiqueta() + ":" + espacios(medioPago.etiqueta()) + FormatoDinero.monto(medioPago.getTotal()));
        }
        System.out.println("Total:    " + FormatoDinero.monto(total));
        System.out.println("==============================");
        System.out.println();
        for (MedioPago medioPago : mediosEnOrden) {
            medioPago.reiniciar();
        }
    }

    private String espacios(String etiqueta) {
        int maximo = 9;
        StringBuilder espacios = new StringBuilder();
        for (int i = etiqueta.length(); i < maximo; i++) {
            espacios.append(" ");
        }
        return espacios.toString();
    }
}
