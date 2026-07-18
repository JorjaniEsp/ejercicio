package themes.poo.biblioteca;

import java.util.Objects;

public abstract class Material {
    private String titulo;
    private String codigoInventario;
    private boolean estado;

    public Material(String titulo, String codigoInventario) {
        if(codigoInventario == null || codigoInventario.isBlank())
            throw new IllegalArgumentException("Código de inventario no puede ser nulo o vacío");
        this.estado = false;
        this.titulo = titulo;
        this.codigoInventario = codigoInventario;
    }

    public boolean isEstado() {
        return estado;
    }

    void setEstado(boolean estado) {
        this.estado = estado;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getCodigoInventario() {
        return codigoInventario;
    }

    public String mostrarFicha() {
        return "[Título: " + titulo + ", Código: " + codigoInventario + ", Prestado: "+ estado +"]";
    }

    @Override
    public boolean equals(Object o) {
        if( o == this) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Material material = (Material) o;
        return Objects.equals(codigoInventario, material.codigoInventario);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(codigoInventario);
    }

    public abstract int calcularDiasPrestamo();
}
