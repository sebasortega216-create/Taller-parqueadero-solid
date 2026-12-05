package parqueadero.servicio;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Caja {

    private List<MedioPago> mediosEnOrden = new ArrayList<>();
    private Map<String, MedioPago> mediosPorNombre = new LinkedHashMap<>();

    public Caja() {
        registrarMedio(new PagoEfectivo());
        registrarMedio(new PagoTarjeta());
        registrarMedio(new PagoNequi());
    }

    private void registrarMedio(MedioPago medioPago) {
        mediosEnOrden.add(medioPago);
        mediosPorNombre.put(medioPago.nombre(), medioPago);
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
        System.out.println("Efectivo: " + FormatoDinero.monto(mediosPorNombre.get("EFECTIVO").getTotal()));
        System.out.println("Tarjeta:  " + FormatoDinero.monto(mediosPorNombre.get("TARJETA").getTotal()));
        System.out.println("Nequi:    " + FormatoDinero.monto(mediosPorNombre.get("NEQUI").getTotal()));
        System.out.println("Total:    " + FormatoDinero.monto(total));
        System.out.println("==============================");
        System.out.println();
        for (MedioPago medioPago : mediosEnOrden) {
            medioPago.reiniciar();
        }
    }
}
