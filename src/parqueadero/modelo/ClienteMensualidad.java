package parqueadero.modelo;

public class ClienteMensualidad extends Cliente {

    public ClienteMensualidad(String nombre, String correo) {
        super(nombre, correo, false);
    }

    @Override
    public void pagar(double valor) {
    }

    @Override
    public boolean esMensualidad() {
        return true;
    }
}
