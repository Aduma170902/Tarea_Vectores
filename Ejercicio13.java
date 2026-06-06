import java.util.Random;
import java.util.Vector;

public class Ejercicio13 {

    public static void main(String[] args) {

        Vector<Integer> original = new Vector<>();
        Vector<Integer> resultado = new Vector<>();

        Random random = new Random();

        // Generar 20 números aleatorios entre 1 y 10
        for (int i = 0; i < 20; i++) {
            original.add(random.nextInt(10) + 1);
        }

        System.out.println("Vector original:");
        for (Integer num : original) {
            System.out.print(num + " ");
        }

        // Replicar cada número tantas veces como indique su valor
        for (Integer num : original) {

            for (int j = 0; j < num; j++) {
                resultado.add(num);
            }
        }

        System.out.println("\n\nVector resultante en orden inverso:");

        for (int i = resultado.size() - 1; i >= 0; i--) {
            System.out.print(resultado.get(i) + " ");
        }
    }
}