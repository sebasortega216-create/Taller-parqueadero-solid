package parqueadero.servicio;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import parqueadero.modelo.Registro;

public class GeneradorReporte {

    private List<String> nombresReporte;

    public GeneradorReporte(List<String> nombresReporte) {
        this.nombresReporte = nombresReporte;
    }

    public void generar(List<Registro> registros) {
        Map<String, Integer> cantidades = new LinkedHashMap<>();
        for (String nombre : nombresReporte) {
            cantidades.put(nombre, 0);
        }

        double ingresos = 0;
        for (Registro r : registros) {
            cantidades.put(r.nombrePlural, cantidades.getOrDefault(r.nombrePlural, 0) + 1);
            if (!r.activo) {
                ingresos = ingresos + r.valor;
            }
        }

        System.out.println("====== REPORTE MENSUAL =======");
        for (String nombre : nombresReporte) {
            System.out.println(nombre + ": " + espacios(nombre) + cantidades.getOrDefault(nombre, 0));
        }
        System.out.println("Ingresos:   " + FormatoDinero.monto(ingresos));
        System.out.println("==============================");
        System.out.println();
    }

    private String espacios(String nombre) {
        int maximo = 10;
        StringBuilder espacios = new StringBuilder();
        for (int i = nombre.length(); i < maximo; i++) {
            espacios.append(" ");
        }
        return espacios.toString();
    }
}
