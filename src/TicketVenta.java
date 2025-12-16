import java.util.Scanner;

public class TicketVenta {
    
    


    public static void main(String[] args) {
        System.out.println("Tickets de venta");

        var sc = new Scanner(System.in);

        final double IVA = 0.16;

        double subtotal, montoIva, total, precioPlatano,precioManzana,precioPera,precioUva,precioFresa;

        System.out.print("Ingrese el precio del platano: ");
        precioPlatano = Double.parseDouble(sc.nextLine());

        System.out.print("Ingrese el precio de la manzana: ");
        precioManzana = Double.parseDouble(sc.nextLine());

        System.out.print("Ingrese el precio de la pera: ");
        precioPera = Double.parseDouble(sc.nextLine());

        System.out.print("Ingrese el precio de la uva: ");
        precioUva = Double.parseDouble(sc.nextLine());

        System.out.print("Ingrese el precio de la fresa: ");
        precioFresa = Double.parseDouble(sc.nextLine());

        subtotal = precioPlatano + precioManzana + precioPera + precioUva + precioFresa;
        montoIva = subtotal * IVA;
        total = subtotal + montoIva;

        sc.close();

        System.out.printf("""
                ------TICKET DE VENTA------
                Platano :         %10.2f $
                Manzana :         %10.2f $
                Pera :            %10.2f $
                Uva :             %10.2f $
                Fresa :           %10.2f $
                ---------------------------
                Subtotal:         %10.2f $
                IVA(%.0f%%):        %10.2f  $
                Total:            %10.2f $
                """, precioPlatano, precioManzana, precioPera, precioUva, precioFresa, subtotal, IVA * 100, montoIva, total);


        
    }
}
