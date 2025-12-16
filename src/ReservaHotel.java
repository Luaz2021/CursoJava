
import java.util.Scanner;

public class ReservaHotel {
    public static void main(String[] args) {
        // Nombre del cliente
        // Dias de estancia en el hotel
        // Cuarto cuesta con vista al mar

        // 1 cuarto sin vista = 150.50 x dia
        // 1 cuarto con vista = 190.50 x dia

        //Debe calcular el costo total de la estadia del cliente 

        final var CUARTO_SIN_VISTA = 150.50;
        final var CUARTO_CON_VISTA = 190.50;

        Scanner sc = new Scanner(System.in);

        System.out.print("Nombre del cliente: ");
        var nombre = sc.nextLine();

        System.out.print("Dias de estadia: ");
        var diasEstadia = Integer.parseInt(sc.nextLine());

        System.out.print("Con vista al mar (true/false): ");
        var conVista = Boolean.parseBoolean(sc.nextLine());

        var estadia = conVista ? CUARTO_CON_VISTA : CUARTO_SIN_VISTA;
        var costoTotal = estadia * diasEstadia;


        System.out.printf("""
                       --------Detalles de la reservacion----
                        Cliente: %s
                        Dias de estadia: %d
                        Costo Total: %.2f
                        Habitacion con vista: %s
                """,nombre,diasEstadia,costoTotal,conVista ? "Si ;)" : "No :(");
    
        sc.close();




    }
}
