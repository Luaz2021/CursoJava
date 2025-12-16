import java.util.Scanner;

public class ImprimirElPromediodeClasificaciones {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double suma = 0;

        System.out.println("**Promedio de Clasificaciones**");

        System.out.print("Cuantas calificaciones desea ingresar: ");
        int numeroDeCalificaciones = sc.nextInt();

        int notas [] = new int [numeroDeCalificaciones];

        for (int i = 0; i < numeroDeCalificaciones; i++) {
            System.out.print("Ingrese la calificacion " + (i+1) + ": ");
            notas[i] = sc.nextInt();
            suma += notas[i];
        }
        double promedio = suma / numeroDeCalificaciones;
        System.out.printf("El promedio de las calificaciones es: %.2f%n", promedio);
        sc.close();
    
    }
}
