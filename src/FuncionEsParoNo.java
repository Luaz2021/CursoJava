
import java.util.Scanner;

public class FuncionEsParoNo {

    static boolean esPar(int numero) {
        return (numero % 2 == 0) ? true : false;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Propociona un valor numerico: ");
        int numero = scanner.nextInt();
        scanner.close();

        System.out.println("Numero Par? " + (esPar(numero) ? "si" : "no"));
    }
}
