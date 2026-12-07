package parqueadero.servicio;

public class PagoDaviplata implements MedioPago {

    private double total = 0;
    private int consecutivo = 2001;

    @Override
    public String nombre() {
        return "DAVIPLATA";
    }

    @Override
    public String etiqueta() {
        return "Daviplata";
    }

    @Override
    public ResultadoPago cobrar(double valor) {
        String referencia = "DAVIPLATA-" + consecutivo;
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
