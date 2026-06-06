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

public class Ejercicio18 {

    public static void main(String[] args) {

        Vector<Producto> productos = new Vector<>();

        productos.add(new Producto("Laptop", 4500.50f, 10));
        productos.add(new Producto("Mouse", 75.99f, 25));
        productos.add(new Producto("Teclado", 120.50f, 15));

        System.out.println("Lista de productos:\n");

        for (Producto p : productos) {

            System.out.println("Nombre: " + p.nombre);
            System.out.println("Precio: " + p.precio);
            System.out.println("Cantidad: " + p.cantidad);
            System.out.println("---------------------");
        }
    }
}