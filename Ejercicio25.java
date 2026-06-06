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

public class Ejercicio25 {

    public static void main(String[] args) {

        Vector<Producto> productos = new Vector<>();

        productos.add(new Producto("Laptop", 4500.50f, 10));
        productos.add(new Producto("Mouse", 75.99f, 25));
        productos.add(new Producto("Teclado", 120.50f, 15));

        Producto masCaro = productos.get(0);
        Producto masBarato = productos.get(0);

        for (Producto p : productos) {

            if (p.precio > masCaro.precio) {
                masCaro = p;
            }

            if (p.precio < masBarato.precio) {
                masBarato = p;
            }
        }

        System.out.println("PRODUCTO MÁS CARO");
        System.out.println("Nombre: " + masCaro.nombre);
        System.out.println("Precio: " + masCaro.precio);
        System.out.println("Cantidad: " + masCaro.cantidad);

        System.out.println("\nPRODUCTO MÁS BARATO");
        System.out.println("Nombre: " + masBarato.nombre);
        System.out.println("Precio: " + masBarato.precio);
        System.out.println("Cantidad: " + masBarato.cantidad);
    }
}