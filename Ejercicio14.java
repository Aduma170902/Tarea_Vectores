import java.util.Vector;

public class Ejercicio14 {

    public static void main(String[] args) {

        String texto = "Por ejemplo, almacenando este texto que tiene este punto. en vector de vectores debería quedar separado así.";

        Vector<String> palabras = new Vector<>();
        Vector<Vector<String>> frases = new Vector<>();

        String[] arreglo = texto.split("\\s+");

        for (String palabra : arreglo) {
            palabras.add(palabra);
        }

        System.out.println("VECTOR DE PALABRAS:\n");

        for (String palabra : palabras) {
            System.out.println(palabra);
        }

        Vector<String> fraseActual = new Vector<>();

        for (String palabra : palabras) {

            fraseActual.add(palabra);

            if (palabra.endsWith(".")) {
                frases.add(fraseActual);
                fraseActual = new Vector<>();
            }
        }

        if (!fraseActual.isEmpty()) {
            frases.add(fraseActual);
        }

        System.out.println("\nVECTOR DE FRASES:\n");

        for (int i = 0; i < frases.size(); i++) {

            System.out.println("Frase " + i + ":");

            for (String palabra : frases.get(i)) {
                System.out.print(palabra + " ");
            }

            System.out.println("\n");
        }

        System.out.println("frases[0][0] = " + frases.get(0).get(0));
        System.out.println("frases[0][8] = " + frases.get(0).get(8));
        System.out.println("frases[1][0] = " + frases.get(1).get(0));
    }
}