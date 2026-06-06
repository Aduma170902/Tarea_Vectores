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

public class Ejercicio24 {

    public static void main(String[] args) {

        Vector<Producto> productos = new Vector<>();

        productos.add(new Producto("Laptop", 4500.50f, 10));
        productos.add(new Producto("Mouse", 75.99f, 25));
        productos.add(new Producto("Teclado", 120.50f, 15));

        float sumaPrecios = 0;

        for (Producto p : productos) {
            sumaPrecios += p.precio;
        }

        float promedio = sumaPrecios / productos.size();

        System.out.println("Promedio de precios: " + promedio);
    }
}