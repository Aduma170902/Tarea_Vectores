import java.util.Random;
import java.util.Vector;

public class Ejercicio12 {

    public static void main(String[] args) {

        Vector<Integer> vector1 = new Vector<>();
        Vector<Integer> vector2 = new Vector<>();
        Vector<Integer> vectorMayor = new Vector<>();

        Random random = new Random();

        // Generar 10000 números aleatorios entre 0 y 100
        for (int i = 0; i < 10000; i++) {
            vector1.add(random.nextInt(101));
            vector2.add(random.nextInt(101));
        }

        // Comparar y guardar el mayor en el tercer vector
        for (int i = 0; i < 10000; i++) {

            if (vector1.get(i) > vector2.get(i)) {
                vectorMayor.add(vector1.get(i));
            } else {
                vectorMayor.add(vector2.get(i));
            }
        }

        // Calcular la media
        double suma = 0;

        for (int i = 0; i < vectorMayor.size(); i++) {
            suma += vectorMayor.get(i);
        }

        double media = suma / vectorMayor.size();

        System.out.println("La media es: " + media);
    }
}