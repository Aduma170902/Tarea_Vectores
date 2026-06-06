import java.util.Scanner;
import java.util.Vector;

public class Ejercicio4 {

    public static int contarOcurrencias(Vector<Character> caracteres, char buscado) {
        int contador = 0;

        for (Character c : caracteres) {
            if (c == buscado) {
                contador++;
            }
        }

        return contador;
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        Vector<Character> caracteres = new Vector<>();

        caracteres.add('a');
        caracteres.add('b');
        caracteres.add('a');
        caracteres.add('c');
        caracteres.add('a');
        caracteres.add('d');

        System.out.print("Ingrese un carácter a buscar: ");
        char caracter = teclado.next().charAt(0);

        int cantidad = contarOcurrencias(caracteres, caracter);

        System.out.println("El carácter '" + caracter +
                           "' aparece " + cantidad + " veces.");
    }
}