public class Cuadrado {

    private int numero;

    public Cuadrado(int numero) {
        this.numero = numero;
    }

    public int getCuadrado(String hilo) {
        int cuadrado = numero * numero;
        System.out.println(
                "Número: " + numero +
                        ", Cuadrado: " + cuadrado +
                        ", Hilo: " + hilo
        );
        return cuadrado;
    }
}
