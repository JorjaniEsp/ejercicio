package themes.comparator;

import java.util.*;

public class Producto implements Comparable<Producto> {

    private int precio;
    private String nombre;
    private int stock;
    private String marca;

    public Producto(int precio, String nombre, int stock, String marca) {
        this.precio = precio;
        this.nombre = nombre;
        this.stock = stock;
        this.marca = marca;
    }

    @Override
    public int compareTo(Producto o) {
        int comparacionPrecio = Integer.compare(this.precio, o.precio);
        if(comparacionPrecio != 0){
            return comparacionPrecio;
        }
        return this.nombre.compareTo(o.nombre);
    }

    @Override
    public String toString() {
        return "\n[" +
                "precio=" + precio +
                ", nombre='" + nombre + '\'' +
                ", stock=" + stock +
                ", marca='" + marca + '\'' +
                "]";
    }

    static void main() {

        List<Producto> productos = new ArrayList<>(List.of(
                new Producto(1200, "Laptop", 5, "Lenovo"),
                new Producto(800, "Celular", 10, "Samsung"),
                new Producto(1200, "Audifonos", 15, "Sony"),
                new Producto(450, "Teclado", 20, "Logitech"),
                new Producto(900, "Monitor", 7, "LG")
        ));

        productos.sort( Comparator.comparing( (Producto p) -> p.precio )
                .reversed()
                .thenComparing((Producto p) -> p.nombre) );

        System.out.println(productos);

    }
}
