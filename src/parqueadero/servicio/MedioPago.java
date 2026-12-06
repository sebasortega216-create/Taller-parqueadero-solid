package parqueadero.servicio;

public interface MedioPago {

    String nombre();

    String etiqueta();

    ResultadoPago cobrar(double valor);

    double getTotal();

    void reiniciar();
}
