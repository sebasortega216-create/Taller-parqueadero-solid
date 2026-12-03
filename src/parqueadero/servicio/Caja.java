package parqueadero.servicio;

public class Caja {

    private double totalEfectivo = 0;
    private double totalTarjeta = 0;
    private double totalNequi = 0;
    private int consecutivoNequi = 1000;

    public ResultadoPago registrar(String medioPago, double valor) {
        String referencia = "";
        switch (medioPago) {
            case "EFECTIVO":
                totalEfectivo = totalEfectivo + valor;
                return new ResultadoPago(valor, referencia, true);
            case "TARJETA":
                valor = valor + (valor * 0.03);
                totalTarjeta = totalTarjeta + valor;
                return new ResultadoPago(valor, referencia, true);
            case "NEQUI":
                consecutivoNequi++;
                referencia = "NEQUI-" + consecutivoNequi;
                totalNequi = totalNequi + valor;
                return new ResultadoPago(valor, referencia, true);
            default:
                System.out.println("Medio de pago no valido: " + medioPago);
                System.out.println();
                return new ResultadoPago(valor, referencia, false);
        }
    }

    public void cerrar() {
        double total = totalEfectivo + totalTarjeta + totalNequi;
        System.out.println("======= CIERRE DE CAJA =======");
        System.out.println("Efectivo: " + FormatoDinero.monto(totalEfectivo));
        System.out.println("Tarjeta:  " + FormatoDinero.monto(totalTarjeta));
        System.out.println("Nequi:    " + FormatoDinero.monto(totalNequi));
        System.out.println("Total:    " + FormatoDinero.monto(total));
        System.out.println("==============================");
        System.out.println();
        totalEfectivo = 0;
        totalTarjeta = 0;
        totalNequi = 0;
    }
}
