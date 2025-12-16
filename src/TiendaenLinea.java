
import java.util.Scanner;

public class TiendaenLinea {
    public static void main(String[] args) {
        System.out.println("****Tienda en Linea****");
        // Monto mayor a mil y es miembro de la tienda 10%  monto > 1000.00 && esMiembro == true
        // Si solo es miembro de la tienda 5%  
        // Si no es miembro ni compro mas de 1000 no hay descuento

        Scanner sc = new Scanner(System.in);

        final var MONTO_COMPRA_DESC = 1000.00;

        System.out.print("Cual fue el monto de tu compra: ");
        var monto = Double.parseDouble(sc.nextLine());

        System.out.print("Es miembro de la tienda (true/false): ");
        var esMiembro = Boolean.parseBoolean(sc.nextLine());

        var descuento = 0.0;

        if (monto > MONTO_COMPRA_DESC && esMiembro){
            descuento = 0.10;

        }else if (monto < MONTO_COMPRA_DESC  && esMiembro){
            descuento = 0.05;
        } 
        else{
            descuento = 0;
        }

        double descuentoValor = monto * descuento; 
        double montoFinal = monto - descuentoValor;
        
        System.out.printf("""
                            Felicidades, has obtenido un descuento del %.0f%%
                            Monto de la compra:                        %.2f
                            Monto del descuento:                       %.2f
                            Monto final de la compra con descuento:    %.2f
                        """,descuento * 100,monto,descuentoValor,montoFinal);
                        
        sc.close();



    }
}
