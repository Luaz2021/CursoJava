
import java.util.Scanner;

public class SistemaAdministracionCuentas {
    public static void main(String[] args) {
        // Código de administración de cuentas

        Scanner sc = new Scanner(System.in);
        var salir = false;


        while (!salir) {
            System.out.print("""
                    === Sistema de Administración de Cuentas ===
                    1. Crear cuenta
                    2. Eliminar cuenta
                    3. Salir
                    Escoge una opción:\s""");
            
            int opcion = sc.nextInt();

            switch (opcion){
                case 1 -> System.out.println("Creando cuenta...");
                case 2 -> System.out.println("Eliminando cuenta...");
                case 3 -> {
                    System.out.println("Saliendo del sistema...");
                    salir = true;
                }
                default -> {
                    System.out.println("Opción no válida. Por favor, intenta de nuevo.");
            }
        }
        System.out.println("Gracias por usar el sistema de administración de cuentas.");
    }
        sc.close();
    }
}
