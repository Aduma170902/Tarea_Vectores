import java.util.Scanner;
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

public class Ejercicio20 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        Vector<Producto> productos = new Vector<>();

        productos.add(new Producto("Laptop", 4500.50f, 10));
        productos.add(new Producto("Mouse", 75.99f, 25));
        productos.add(new Producto("Teclado", 120.50f, 15));

        System.out.print("Ingrese el nombre del producto a buscar: ");
        String nombreBuscado = teclado.nextLine();

        boolean encontrado = false;

        for (Producto p : productos) {

            if (p.nombre.equalsIgnoreCase(nombreBuscado)) {

                System.out.println("\nProducto encontrado:");
                System.out.println("Nombre: " + p.nombre);
                System.out.println("Precio: " + p.precio);
                System.out.println("Cantidad: " + p.cantidad);

                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            System.out.println("Producto no encontrado.");
        }
    }
}