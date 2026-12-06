package parqueadero.servicio;

public class PagoTarjeta implements MedioPago {

    private double total = 0;

    @Override
    public String nombre() {
        return "TARJETA";
    }

    @Override
    public String etiqueta() {
        return "Tarjeta";
    }

    @Override
    public ResultadoPago cobrar(double valor) {
        double valorFinal = valor + (valor * 0.03);
        total = total + valorFinal;
        return new ResultadoPago(valorFinal, "", true);
    }

    @Override
    public double getTotal() {
        return total;
    }

    @Override
    public void reiniciar() {
        total = 0;
    }
}
