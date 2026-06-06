import java.util.Scanner;
import java.util.Vector;

public class Ejercicio10 {

    public static float buscarMaximo(Vector<Float> numeros) {

        float maximo = numeros.get(0);

        for (int i = 1; i < numeros.size(); i++) {
            if (numeros.get(i) > maximo) {
                maximo = numeros.get(i);
            }
        }

        return maximo;
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        Vector<Float> numeros = new Vector<>();

        for (int i = 0; i < 3; i++) {
            System.out.print("Ingrese un número: ");
            numeros.add(teclado.nextFloat());
        }

        System.out.println("El valor máximo es: " + buscarMaximo(numeros));
    }
}