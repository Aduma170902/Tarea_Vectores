import java.util.Vector;

public class Ejercicio6 {

    public static float calcularPromedio(Vector<Float> numeros) {

        float suma = 0;

        for (Float numero : numeros) {
            suma += numero;
        }

        return suma / numeros.size();
    }

    public static void main(String[] args) {

        Vector<Float> numeros = new Vector<>();

        numeros.add(10.5f);
        numeros.add(20.0f);
        numeros.add(15.5f);
        numeros.add(18.0f);
        numeros.add(16.0f);

        float promedio = calcularPromedio(numeros);

        System.out.println("El promedio es: " + promedio);
    }
}