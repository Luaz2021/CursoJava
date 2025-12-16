
import java.util.Scanner;

public class DibujarRectangulo {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Dibujar un rectángulo");
        System.out.print("Proporcione el numero de filas: ");
        int filas = sc.nextInt();

        // Iterar sobre cada fila del triangulo
        for(var fila = 1; fila<=filas; fila++){
            var espaciosBlanco = " ".repeat(filas - fila);
            var astericos = "*".repeat((2 * fila) - 1);
            System.out.println(espaciosBlanco + astericos);
        } 
        sc.close();
    }
}
