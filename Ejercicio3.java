import java.util.Vector;

public class Ejercicio3 {

    public static int sumarElementos(Vector<Integer> numeros) {
        int suma = 0;

        for (Integer numero : numeros) {
            suma += numero;
        }

        return suma;
    }

    public static void main(String[] args) {

        Vector<Integer> numeros = new Vector<>();

        numeros.add(1);
        numeros.add(2);
        numeros.add(3);
        numeros.add(4);
        numeros.add(5);

        int resultado = sumarElementos(numeros);

        System.out.println("La suma de los elementos es: " + resultado);
    }
}