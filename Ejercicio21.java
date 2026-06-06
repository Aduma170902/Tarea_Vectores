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

public class Ejercicio21 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        Vector<Producto> productos = new Vector<>();

        // Productos iniciales
        productos.add(new Producto("Laptop", 4500.50f, 10));
        productos.add(new Producto("Mouse", 75.99f, 25));
        productos.add(new Producto("Teclado", 120.50f, 15));

        // Solicitar datos del nuevo producto
        System.out.println("Ingrese los datos del nuevo producto:");

        System.out.print("Nombre: ");
        String nombre = teclado.nextLine();

        System.out.print("Precio: ");
        float precio = teclado.nextFloat();

        System.out.print("Cantidad: ");
        int cantidad = teclado.nextInt();

        // Agregar producto al vector
        productos.add(new Producto(nombre, precio, cantidad));

        // Mostrar inventario actualizado
        System.out.println("\nInventario actualizado:");

        for (Producto p : productos) {

            System.out.println("---------------------");
            System.out.println("Nombre: " + p.nombre);
            System.out.println("Precio: " + p.precio);
            System.out.println("Cantidad: " + p.cantidad);
        }
    }
}