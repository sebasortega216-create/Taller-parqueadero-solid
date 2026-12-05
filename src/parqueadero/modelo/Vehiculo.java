package parqueadero.modelo;

public abstract class Vehiculo {

    private String tipo;
    private String nombrePlural;
    private double tarifaPorHora;
    private int cupos;

    protected Vehiculo(String tipo, String nombrePlural, double tarifaPorHora, int cupos) {
        this.tipo = tipo;
        this.nombrePlural = nombrePlural;
        this.tarifaPorHora = tarifaPorHora;
        this.cupos = cupos;
    }

    public abstract String getIdentificador();

    public String getPlaca() {
        return getIdentificador();
    }

    public String getTipo() {
        return tipo;
    }

    public String getNombrePlural() {
        return nombrePlural;
    }

    public double getTarifaPorHora() {
        return tarifaPorHora;
    }

    public int getCupos() {
        return cupos;
    }
}
