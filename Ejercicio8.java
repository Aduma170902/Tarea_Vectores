import java.util.Scanner;
import java.util.Vector;

public class Ejercicio8 {

    public static void eliminarElemento(Vector<Integer> numeros, int valor) {

        if (numeros.contains(valor)) {
            numeros.remove(Integer.valueOf(valor));
            System.out.println("Elemento eliminado.");
        } else {
            System.out.println("Elemento no encontrado.");
        }

        System.out.println("Vector actual:");

        for (Integer numero : numeros) {
            System.out.print(numero + " ");
        }
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        Vector<Integer> numeros = new Vector<>();

        numeros.add(10);
        numeros.add(20);
        numeros.add(30);
        numeros.add(20);
        numeros.add(40);

        System.out.print("Ingrese el número a eliminar: ");
        int valor = teclado.nextInt();

        eliminarElemento(numeros, valor);
    }
}