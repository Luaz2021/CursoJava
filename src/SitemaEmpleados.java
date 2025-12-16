import java.util.Scanner;

public class SitemaEmpleados {
    public static void main(String[] args) {
        System.out.println("Sistema de empleados");

        var consola = new Scanner(System.in);

        // Nombre del empleado 
        System.out.println("Ingresa el nombre del empleado: ");
        var nombre = consola.nextLine();

        // Edad del empleado
        System.out.println("Ingresa la edad del empleado: ");
        var edad = Integer.parseInt(consola.nextLine());

        // Salario del empleado
        System.out.println("Ingresa el salario del empleado: ");
        var salario = Double.parseDouble(consola.nextLine());

        // Es jefe de departamento
        System.out.println("Es jefe de departamento (true/false)");
        var esJefe = Boolean.parseBoolean(consola.nextLine());

        //Imprimir los valores del empleado
        System.out.println("\nDatos del empleado");
        System.out.printf("\tNombre: %s%n", nombre);
        System.out.printf("\tEdad: %d años%n", edad);
        System.out.printf("\tSalario: %.2f%n", salario);
        System.out.printf("\tEs jefe de departamento: %b%n", esJefe);

    }
}
