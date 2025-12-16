import java.util.Scanner;

public class SistemaDescuentoVip {
    public static void main(String[] args) {
        System.out.println("Sistema de descuentos VIP");
        final var N_PRODUCTOS_DESCUENTOS = 10;
        var cs = new Scanner(System.in);

        System.out.println("Cuantos productos compraste hoy");
        var cantidadProductos = Integer.parseInt(cs.nextLine());
        
        System.out.print("Tienes la menbresia de la tienda (true/false)? ");
        var tienesMembresia = Boolean.parseBoolean(cs.nextLine());

        var esElegibleDescuento = cantidadProductos >= N_PRODUCTOS_DESCUENTOS && tienesMembresia;

        System.out.println("Es elegible para el descuento VIP :" + esElegibleDescuento);
        cs.close();
    }
}
