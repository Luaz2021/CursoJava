
import java.util.Scanner;

public class SistemadeAutenticacion {
    public static void main(String[] args) {
        final var PASSWORD = "admin123";
        final var USUARIO = "admin";

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el usuario: ");
        String usuario = scanner.nextLine();
        System.out.print("Ingrese la contraseña: ");
        String password = scanner.nextLine();

        if (usuario.equals(USUARIO) && password.equals(PASSWORD)) {
            System.out.println("Autenticación exitosa. ¡Bienvenido, " + USUARIO + "!");
        } else if (!usuario.equals(USUARIO) && password.equals(PASSWORD)){
            System.out.println("Error de autenticación. Usuario incorrecto.");
        } else if (usuario.equals(USUARIO) && !password.equals(PASSWORD)){
            System.out.println("Error de autenticación. Contraseña incorrecta.");
        } else {
            System.out.println("Error de autenticación. Usuario y contraseña incorrectos.");
        }
        scanner.close();
        
    }
}
