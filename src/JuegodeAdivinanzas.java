import java.util.Random;
import java.util.Scanner;

public class JuegodeAdivinanzas {
    public static void main(String[] args) {
        //El usuario debe adivinar un numero secreto entre 1 y 50 
        // El limite de intentos es de 10 veces 
        // Se debe informar al usuario si el numero es mayor o menor al numero secreto
        // Se debe usar la clases Random y Scanner

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int numeroSecreto = random.nextInt(50) + 1; // Numero entre 1 y 50
        int intentosMaximos = 10;
        int numerodeIntentos = 0;
        boolean numeroAdivinado = false;

        System.out.println("***Juego de Adivinanzas***");
        System.out.println("Adivina el numero secreto entre 1 y 50");

        System.out.print("Ingrese un numero tienes " + intentosMaximos + " intentos: ");
        int numeroIngresado = sc.nextInt();

        for (int intento = 1; intento <= intentosMaximos; intento++) {
            if (numeroIngresado == numeroSecreto) {
                System.out.println("Felicidades! Has adivinado el numero secreto: " + numeroSecreto);
                System.out.println("Numero de intentos: " + numerodeIntentos);
                numeroAdivinado = true;
                break;
            } else if (numeroIngresado < numeroSecreto) {
                System.out.println("El numero secreto es mayor. Intento " + intento + " de " + intentosMaximos);
            } else {
                System.out.println("El numero secreto es menor. Intento " + intento + " de " + intentosMaximos);
            }

            if (intento < intentosMaximos) {
                numerodeIntentos++;
                System.out.print("Ingresa otro numero: ");
                numeroIngresado = sc.nextInt();
            }
        }


    }
}
