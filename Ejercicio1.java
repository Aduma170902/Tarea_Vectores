import java.util.Scanner;
import java.util.Vector;

public class Ejercicio1 {

    public static void agregarElementos(Vector<Integer> numeros) {
        Scanner teclado = new Scanner(System.in);

        for (int i = 0; i < 5; i++) {
            System.out.print("Ingrese un número entero: ");
            int num = teclado.nextInt();
            numeros.add(num);
        }
    }

    public static void main(String[] args) {
        Vector<Integer> numeros = new Vector<>();

        agregarElementos(numeros);

        System.out.println("\nElementos almacenados en el vector:");
        for (int numero : numeros) {
            System.out.print(numero + " ");
        }
    }
}