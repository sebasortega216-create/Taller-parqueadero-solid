package parqueadero.modelo;

public class Bicicleta extends Vehiculo {

    private String codigoFicha;

    public Bicicleta(String codigoFicha) {
        super("BICICLETA", "Bicicletas", 500, 5);
        this.codigoFicha = codigoFicha;
    }

    @Override
    public String getIdentificador() {
        return codigoFicha;
    }

    @Override
    public String getPlaca() {
        throw new UnsupportedOperationException("Las bicicletas no tienen placa");
    }

    public String getCodigoFicha() {
        return codigoFicha;
    }
}
