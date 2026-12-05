package parqueadero.servicio;

public class PagoNequi implements MedioPago {

    private double total = 0;
    private int consecutivo = 1000;

    @Override
    public String nombre() {
        return "NEQUI";
    }

    @Override
    public ResultadoPago cobrar(double valor) {
        consecutivo++;
        String referencia = "NEQUI-" + consecutivo;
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
        consecutivo = 1000;
    }
}
