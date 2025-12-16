
import java.util.Scanner;

public class RecetadeCocina {
public static void main(String[] args) {
    Scanner consola = new Scanner(System.in);
    
    System.out.println("***Recetas de cocina***");
    System.out.print("Ingrese el nombre: ");
    var nombreReceta = consola.nextLine();
    System.out.print("Ingrese los ingredientes: ");
    var ingredientes = consola.nextLine();
    System.out.print("Ingrese el tiempo de preparacion(min): ");
    var preparacion = Integer.parseInt(consola.nextLine());
    System.out.println("Ingrese la dificultad (facil, medio, dificil):");
    var dificultad = consola.nextLine();

    System.out.println("\n--- Receta de cocina ---");
    System.out.printf("%-25s %s%n", "Nombre:", nombreReceta);
    System.out.printf("%-25s %s%n", "Ingredientes:", ingredientes);
    System.out.printf("%-25s %d minutos%n", "Tiempo de preparacion:", preparacion);
    System.out.printf("%-25s %s%n", "Dificultad:", dificultad);
    System.out.println("------------------------");


}
}
