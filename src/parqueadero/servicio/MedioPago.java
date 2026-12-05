package parqueadero.servicio;

public interface MedioPago {

    String nombre();

    ResultadoPago cobrar(double valor);

    double getTotal();

    void reiniciar();
}
