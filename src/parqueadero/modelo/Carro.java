package parqueadero.modelo;

public class Carro extends Vehiculo {

    private String placa;

    public Carro(String placa) {
        super("CARRO", "Carros", 4000, 2);
        this.placa = placa;
    }

    @Override
    public String getIdentificador() {
        return placa;
    }
}
