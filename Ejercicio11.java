import java.util.Iterator;
import java.util.Vector;

public class Ejercicio11 {

    public static void main(String[] args) {

        Vector<Integer> numeros = new Vector<>();

        for (int i = 1; i <= 100; i++) {
            numeros.add(i);
        }

        System.out.println("Usando size() y get():");

        for (int i = 0; i < numeros.size(); i++) {
            System.out.print(numeros.get(i) + " ");
        }

        System.out.println("\n");

        System.out.println("Usando Iterator:");

        Iterator<Integer> it = numeros.iterator();

        while (it.hasNext()) {
            System.out.print(it.next() + " ");
        }
    }
}