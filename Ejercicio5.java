import java.util.Scanner;
import java.util.Vector;

public class Ejercicio5 {

    public static boolean buscarNombre(Vector<String> nombres, String nombreBuscado) {

        for (String nombre : nombres) {
            if (nombre.equalsIgnoreCase(nombreBuscado)) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        Vector<String> nombres = new Vector<>();

        nombres.add("Juan");
        nombres.add("Maria");
        nombres.add("Carlos");
        nombres.add("Ana");
        nombres.add("Pedro");

        System.out.print("Ingrese un nombre a buscar: ");
        String nombreBuscado = teclado.nextLine();

        if (buscarNombre(nombres, nombreBuscado)) {
            System.out.println("El nombre existe en el vector.");
        } else {
            System.out.println("El nombre no existe en el vector.");
        }
    }
}