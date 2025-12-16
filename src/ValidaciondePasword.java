
import java.util.Scanner;

public class ValidaciondePasword {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean passwordValido = false;
        System.out.println("***Validar Password***");

        while(!passwordValido) {
            System.out.println("El password debe cumplir con los siguientes requisitos(6 caracteres minimo)");
            System.out.print("Ingrese su password: ");

            String password = sc.nextLine();

        if(password.length() >= 6) {
            System.out.println("Password valido");
            passwordValido = true;
        } else {
            System.out.println("Password invalido");
        }
        }
        sc.close();
    }
}
