import java.util.Vector;

class Producto {

    String nombre;
    float precio;
    int cantidad;

    public Producto(String nombre, float precio, int cantidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }
}

public class Ejercicio19 {

    public static void main(String[] args) {

        Vector<Producto> productos = new Vector<>();

        productos.add(new Producto("Laptop", 4500.50f, 10));
        productos.add(new Producto("Mouse", 75.99f, 25));
        productos.add(new Producto("Teclado", 120.50f, 15));

        float totalInventario = 0;

        for (Producto p : productos) {

            float subtotal = p.precio * p.cantidad;

            System.out.println(
                p.nombre + " -> " +
                p.precio + " x " +
                p.cantidad + " = " +
                subtotal
            );

            totalInventario += subtotal;
        }

        System.out.println("\nValor total del inventario: " + totalInventario);
    }
}