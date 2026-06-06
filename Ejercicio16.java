import java.util.Scanner;
import java.util.Vector;

public class Ejercicio16 {

    // Genera los números primos menores que n
    public static void generarPrimos(int n, Vector<Integer> primos) {

        int inicio = 2;

        if (!primos.isEmpty()) {
            inicio = primos.lastElement() + 1;

            if (inicio >= n) {
                return;
            }
        }

        for (int i = inicio; i < n; i++) {

            boolean esPrimo = true;

            for (int j = 2; j * j <= i; j++) {

                if (i % j == 0) {
                    esPrimo = false;
                    break;
                }
            }

            if (esPrimo) {
                primos.add(i);
            }
        }
    }

    // Factorización prima
    public static void factorizar(int numero, Vector<Integer> primos) {

        int original = numero;

        int limite = (int) Math.sqrt(numero) + 1;

        generarPrimos(limite, primos);

        System.out.print(original + " = ");

        boolean primero = true;

        for (Integer primo : primos) {

            if (primo * primo > numero) {
                break;
            }

            int exponente = 0;

            while (numero % primo == 0) {
                exponente++;
                numero /= primo;
            }

            if (exponente > 0) {

                if (!primero) {
                    System.out.print(" * ");
                }

                System.out.print(primo);

                if (exponente > 1) {
                    System.out.print("^" + exponente);
                }

                primero = false;
            }
        }

        if (numero > 1) {

            if (!primero) {
                System.out.print(" * ");
            }

            System.out.print(numero);
        }

        System.out.println();
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        Vector<Integer> primos = new Vector<>();

        System.out.println("Ingrese números positivos (0 para terminar):");

        while (true) {

            int numero = teclado.nextInt();

            if (numero == 0) {
                break;
            }

            factorizar(numero, primos);
        }
    }
}