package parqueadero.servicio;

public class PagoNequi implements MedioPago {

    private double total = 0;
    private int consecutivo = 1001;

    @Override
    public String nombre() {
        return "NEQUI";
    }

    @Override
    public String etiqueta() {
        return "Nequi";
    }

    @Override
    public ResultadoPago cobrar(double valor) {
        String referencia = "NEQUI-" + consecutivo;
        consecutivo = consecutivo + 1;
        total = total + valor;
        return new ResultadoPago(valor, referencia, true);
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
