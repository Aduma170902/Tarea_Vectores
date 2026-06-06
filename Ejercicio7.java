import java.util.Collections;
import java.util.Scanner;
import java.util.Vector;

public class Ejercicio7 {

    public static void ordenarVector(Vector<Integer> numeros) {

        Collections.sort(numeros);

        System.out.println("\nVector ordenado:");

        for (Integer numero : numeros) {
            System.out.print(numero + " ");
        }
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        Vector<Integer> numeros = new Vector<>();

        for (int i = 0; i < 5; i++) {
            System.out.print("Ingrese un número: ");
            numeros.add(teclado.nextInt());
        }

        ordenarVector(numeros);
    }
}