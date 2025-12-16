
import java.util.Scanner;

public class EstaciondelAno {
    public static void main(String[] args) {
        // meses 1,2, o 12 -> Invierno
        // meses 3,4,5 -> Primavera
        // meses 6,7,8 -> Verano
        // meses 9,10,11 -> Otoño
        // Cualquier otro valor -> Desconocido
        Scanner sc = new Scanner(System.in);

        System.out.print("Indique el mes del año (1-12): ");
        var mes = Integer.parseInt(System.console().readLine());
        
        var estacion = switch (mes) {
            case 1, 2, 12 -> "Invierno";
            case 3,4,5 -> "Primavera";
            case 6,7,8 -> "Verano";
            case 9,10,11 -> "Otoño";
            default -> "Desconocido";
        };
        System.out.println("La Estacion es = " + estacion);
        sc.close();
    }
}
