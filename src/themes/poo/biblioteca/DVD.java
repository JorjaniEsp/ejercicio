package themes.poo.biblioteca;

public class DVD extends Material {
    public DVD(String titulo, String codigoInventario) {
        super(titulo, codigoInventario);
    }

    @Override
    public int calcularDiasPrestamo() {
        return 13;
    }
}
