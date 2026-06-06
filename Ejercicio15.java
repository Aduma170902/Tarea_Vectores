import java.util.Vector;

public class Ejercicio15 {

    public static void ordenamientoBurbuja(Vector<Integer> numeros) {

        int n = numeros.size();

        for (int i = 0; i < n - 1; i++) {

            for (int j = 0; j < n - 1 - i; j++) {

                if (numeros.get(j) > numeros.get(j + 1)) {

                    int aux = numeros.get(j);

                    numeros.set(j, numeros.get(j + 1));
                    numeros.set(j + 1, aux);
                }
            }

            System.out.print("Iteración " + (i + 1) + ": ");

            for (Integer num : numeros) {
                System.out.print(num + " ");
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        Vector<Integer> numeros = new Vector<>();

        numeros.add(84);
        numeros.add(34);
        numeros.add(12);
        numeros.add(9);
        numeros.add(102);
        numeros.add(45);
        numeros.add(7);
        numeros.add(33);
        numeros.add(17);

        System.out.print("Vector inicial: ");

        for (Integer num : numeros) {
            System.out.print(num + " ");
        }

        System.out.println("\n");

        ordenamientoBurbuja(numeros);

        System.out.print("\nVector ordenado: ");

        for (Integer num : numeros) {
            System.out.print(num + " ");
        }
    }
}