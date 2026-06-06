import java.util.Vector;

public class Ejercicio17 {

    public static Vector<Vector<Double>> multiplicarMatrices(
            Vector<Vector<Double>> A,
            Vector<Vector<Double>> B) {

        int n = A.size();
        int m = A.get(0).size();

        int filasB = B.size();
        int q = B.get(0).size();

        // Verificar compatibilidad
        if (m != filasB) {
            System.out.println("No se pueden multiplicar las matrices.");
            return null;
        }

        Vector<Vector<Double>> resultado = new Vector<>();

        for (int i = 0; i < n; i++) {

            Vector<Double> fila = new Vector<>();

            for (int j = 0; j < q; j++) {

                double suma = 0;

                for (int k = 0; k < m; k++) {
                    suma += A.get(i).get(k) * B.get(k).get(j);
                }

                fila.add(suma);
            }

            resultado.add(fila);
        }

        return resultado;
    }

    public static void imprimirMatriz(Vector<Vector<Double>> matriz) {

        for (Vector<Double> fila : matriz) {

            for (Double valor : fila) {
                System.out.print(valor + "\t");
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        Vector<Vector<Double>> A = new Vector<>();

        Vector<Double> fila1 = new Vector<>();
        fila1.add(1.0);
        fila1.add(2.0);

        Vector<Double> fila2 = new Vector<>();
        fila2.add(3.0);
        fila2.add(4.0);

        A.add(fila1);
        A.add(fila2);

        Vector<Vector<Double>> B = new Vector<>();

        Vector<Double> fila3 = new Vector<>();
        fila3.add(5.0);
        fila3.add(6.0);

        Vector<Double> fila4 = new Vector<>();
        fila4.add(7.0);
        fila4.add(8.0);

        B.add(fila3);
        B.add(fila4);

        Vector<Vector<Double>> C = multiplicarMatrices(A, B);

        System.out.println("Matriz resultado:");

        imprimirMatriz(C);
    }
}