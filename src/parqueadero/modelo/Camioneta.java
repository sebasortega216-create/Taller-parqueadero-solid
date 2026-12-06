package parqueadero.modelo;

public class Camioneta extends Vehiculo {

    private String placa;

    public Camioneta(String placa) {
        super("CAMIONETA", "Camionetas", 5000, 1);
        this.placa = placa;
    }

    @Override
    public String getIdentificador() {
        return placa;
    }
}
