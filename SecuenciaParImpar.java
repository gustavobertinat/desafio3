import java.util.Random;

public class SecuenciaParImpar {
    public static void main(String[] args) {
        Random random = new Random();
        int sumaImpares = 0;

        while (sumaImpares <= 25) {
            int numero = random.nextInt(11); // Números entre 0 y 10 inclusive
            if (numero % 2 == 0) {
                System.out.println(numero + " es par");
            } else {
                System.out.println(numero + " es impar");
                sumaImpares += numero;
            }
        }

        System.out.println("La suma de impares es: " + sumaImpares);
    }
}
