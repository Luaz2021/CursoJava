import java.util.Scanner;

public class SistemaPrestamoLibros {
    public static void main(String[] args) {
        System.out.println("Sistema de Prestamo de Libros");

        final var DISTACIA_PERMITIDA_KM = 3;
        var cs = new Scanner(System.in);

        System.out.print("Cuentas con el carnet de estudiante (true/false)? ");
        var tieneCredencial = Boolean.parseBoolean(cs.nextLine());

        System.out.print("A cuantos KM vives de la biblioteca?: ");
        var distanciaBiblioteca = Integer.parseInt(cs.nextLine());

        var esElegiblePrestamo = tieneCredencial || distanciaBiblioteca < DISTACIA_PERMITIDA_KM;

        System.out.println("Es elegible para el prestamo :" + esElegiblePrestamo);
        cs.close();
    }
}
