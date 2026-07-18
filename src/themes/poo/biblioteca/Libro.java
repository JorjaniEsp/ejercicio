package themes.poo.biblioteca;

import java.util.ArrayList;
import java.util.List;

public class Libro  extends Material {
    private List<Autor> autores;

    public Libro(String titulo, String codigoInventario, List<Autor> autores) {
        super(titulo, codigoInventario);
        this.autores = new ArrayList<>(autores);
    }

    public List<Autor> getAutor() {
        return new ArrayList<>(autores);
    }

    public void setAutor(List<Autor> autores) {
        this.autores = autores;
    }

    @Override
    public int calcularDiasPrestamo() {
        return 14;
    }
}
