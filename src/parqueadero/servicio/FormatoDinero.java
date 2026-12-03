package parqueadero.servicio;

import java.util.Locale;

public class FormatoDinero {

    private FormatoDinero() {
    }

    public static String monto(double valor) {
        return String.format(Locale.ROOT, "$%,.0f", valor).replace(',', '.');
    }
}
