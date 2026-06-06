import java.util.Scanner;
import java.util.Vector;

public class Ejercicio9 {

    public static String concatenarElementos(Vector<String> palabras) {

        String resultado = "";

        for (String palabra : palabras) {
            resultado += palabra + " ";
        }

        return resultado.trim();
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        Vector<String> palabras = new Vector<>();

        for (int i = 0; i < 4; i++) {
            System.out.print("Ingrese una palabra: ");
            palabras.add(teclado.next());
        }

        System.out.println("\nFrase formada:");
        System.out.println(concatenarElementos(palabras));
    }
}