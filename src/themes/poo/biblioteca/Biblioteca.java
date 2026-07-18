package themes.poo.biblioteca;

import java.util.HashMap;
import java.util.Map;

public class Biblioteca {
    private Map<String, Material> materiales;

    public Biblioteca() {
        this.materiales = new HashMap<>();
    }

    public void agregaMaterial(Material m) {
        materiales.put(m.getCodigoInventario(), m);
    }

    public Material buscarMaterial(String codigoInventario) throws CodigoInvalidoException {
        if (codigoInventario == null || codigoInventario.isBlank()) {
            throw new CodigoInvalidoException("Código inválido: formato incorrecto");
        }
        Material m = materiales.get(codigoInventario);
        if (m == null) {
            throw new CodigoInvalidoException("Código inválido: no se encuentra en el registro");
        }
        return m;
    }

    public void prestar(String codigo) throws CodigoInvalidoException, PrestadoInvalidoException {
        Material m = buscarMaterial(codigo); // propaga CodigoInvalidoException tal cual, si aplica
        if (m.isEstado()) {
            throw new PrestadoInvalidoException("Material actualmente prestado");
        }
        m.setEstado(true);
    }

    public void devolverMaterial(String codigoInventario) throws CodigoInvalidoException {
        Material m = buscarMaterial(codigoInventario); // sin try-catch, se propaga sola
        m.setEstado(false);
    }
}
