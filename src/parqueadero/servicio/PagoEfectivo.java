package parqueadero.servicio;

public class PagoEfectivo implements MedioPago {

    private double total = 0;

    @Override
    public String nombre() {
        return "EFECTIVO";
    }

    @Override
    public String etiqueta() {
        return "Efectivo";
    }

    @Override
    public ResultadoPago cobrar(double valor) {
        total = total + valor;
        return new ResultadoPago(valor, "", true);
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
