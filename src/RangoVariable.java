import java.util.Scanner;

public class RangoVariable {
   public static void main(String[] args) {
    var consola = new Scanner(System.in);

    System.out.println("Proporciona un dato entero");
    var dato = Integer.parseInt(consola.nextLine());

    //Revisamos si esta dentro de rango(entra 1 y 10)
    var estaDentroRango = dato >= 1 && dato <= 10;
    System.out.println("estaDentroRango = " + estaDentroRango);

    //Revisar la logica inversa, si el dato esta fuera de rango
    var estaFueraRango = !estaDentroRango;
    System.out.println("estaFueraRango = " + estaFueraRango);



   }

}
