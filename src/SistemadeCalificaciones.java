
import java.util.Scanner;



public class SistemadeCalificaciones {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Indique la calificación (0-10): ");
        var calificacion = Integer.parseInt(sc.nextLine());

        var calificacionTexto = switch(calificacion){
            case 9, 10 -> "A";
            case 8 -> "B";
            case 7 -> "C";
            case 6 -> "D";
            case 0, 1, 2, 3, 4, 5 -> "F";
            default -> "Valor desconocido";
        };
        
        System.out.println("Calificación: " + calificacionTexto);
        sc.close();

    }

}
