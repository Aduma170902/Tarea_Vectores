import java.util.Vector;

public class Ejercicio2 {

    public static void mostrarElementos(Vector<Float> numeros) {
        System.out.println("Elementos del vector:");

        for (Float numero : numeros) {
            System.out.println(numero);
        }
    }

    public static void main(String[] args) {

        Vector<Float> numeros = new Vector<>();

        numeros.add(1.5f);
        numeros.add(2.8f);
        numeros.add(3.2f);
        numeros.add(4.7f);
        numeros.add(5.9f);

        mostrarElementos(numeros);
    }
}