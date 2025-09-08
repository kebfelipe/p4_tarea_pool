import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Main {
    public static void main(String[] args) {
        List<Integer> numeros = obtenerNumeros();
        List<Future<Integer>> resultado = new ArrayList<>();

        ExecutorService pool = Executors.newFixedThreadPool(4);
        for (int x = 0; x < numeros.size(); x++) {
            try {
                final int numero = numeros.get(x);
                resultado.add(pool.submit(() -> new Cuadrado(numero).getCuadrado(Thread.currentThread().getName())));
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        pool.shutdown();

        for (int x = 0; x < resultado.size(); x++) {
            try {
                int numero = resultado.get(x).get();
                System.out.println((x + 1) + "^2 =" + numero);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            } catch (ExecutionException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static List<Integer> obtenerNumeros() {
        List<Integer> numeros = new ArrayList<>();
        for (int x = 1; x <= 20; x++) {
            numeros.add(x);
        }
        return numeros;
    }
}