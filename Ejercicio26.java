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

public class Ejercicio26 {

    public static void main(String[] args) {

        Vector<Producto> productos = new Vector<>();

        productos.add(new Producto("Laptop", 4500.50f, 10));
        productos.add(new Producto("Mouse", 75.99f, 25));
        productos.add(new Producto("Teclado", 120.50f, 15));
        productos.add(new Producto("Monitor", 950.75f, 8));

        // Ordenamiento burbuja por precio
        for (int i = 0; i < productos.size() - 1; i++) {

            for (int j = 0; j < productos.size() - 1 - i; j++) {

                if (productos.get(j).precio > productos.get(j + 1).precio) {

                    Producto aux = productos.get(j);

                    productos.set(j, productos.get(j + 1));
                    productos.set(j + 1, aux);
                }
            }
        }

        System.out.println("Productos ordenados por precio:\n");

        for (Producto p : productos) {

            System.out.println("Nombre: " + p.nombre);
            System.out.println("Precio: " + p.precio);
            System.out.println("Cantidad: " + p.cantidad);
            System.out.println("---------------------");
        }
    }
}