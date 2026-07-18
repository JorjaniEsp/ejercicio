package themes.poo.biblioteca;

public class Revista extends Material {

    public Revista(String titulo, String codigoInventario) {
        super(titulo, codigoInventario);
    }

    @Override
    public int calcularDiasPrestamo() {
        return 7;
    }
}
