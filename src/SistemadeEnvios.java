
import java.util.Scanner;

public class SistemadeEnvios {
    public static void main(String[] args) {
        final var TARIFA_NACIONAL = 10;
        final var TARIFA_INTERNACIONAL = 20;

        Scanner scanner = new Scanner(System.in);
        
        var destino = "";
        var peso = 0.0;
        var costoEnvio = 0.0;
        
        
        System.out.print("Ingrese el destino del paquete (Nacional/Internacional): ");
        destino = scanner.nextLine();
        System.out.print("Ingrese el peso del paquete en kg: ");
        peso = scanner.nextDouble();

        if (destino.equalsIgnoreCase("Nacional")) {
            costoEnvio = TARIFA_NACIONAL * peso;
        } else if (destino.equalsIgnoreCase("Internacional")) {
            costoEnvio = TARIFA_INTERNACIONAL * peso;
        } else {
            System.out.println("Destino no válido. Por favor ingrese 'Nacional' o 'Internacional'.");
            scanner.close();
            return;
        }

        System.out.println("Costo del envío: $" + costoEnvio);
        scanner.close();

    }
}
