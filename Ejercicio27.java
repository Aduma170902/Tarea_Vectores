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

public class Ejercicio27 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        Vector<Producto> productos = new Vector<>();

        productos.add(new Producto("Laptop", 4500.50f, 10));
        productos.add(new Producto("Mouse", 75.99f, 25));
        productos.add(new Producto("Teclado", 120.50f, 15));
        productos.add(new Producto("Monitor", 950.75f, 8));

        System.out.print("Ingrese el precio límite: ");
        float limite = teclado.nextFloat();

        int contador = 0;

        for (Producto p : productos) {

            if (p.precio > limite) {
                contador++;
            }
        }

        System.out.println(
            "Cantidad de productos con precio mayor a "
            + limite + ": " + contador
        );
    }
}