package parqueadero.modelo;

public class Moto extends Vehiculo {

    private String placa;

    public Moto(String placa) {
        super("MOTO", "Motos", 2000, 3);
        this.placa = placa;
    }

    @Override
    public String getIdentificador() {
        return placa;
    }
}
