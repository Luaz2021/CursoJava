
import java.util.Scanner;

public class Mayor2numeros {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Ingrese le primer numero: ");
        var numero1 = Integer.parseInt(sc.nextLine());

        System.out.print("Ingrese el segundo numero: ");
        var numero2 = Integer.parseInt(sc.nextLine());

        var numeroMayor = numero1 > numero2 ? numero1 : numero2;

        System.out.println("El numero mayor es: " + numeroMayor);

        sc.close();
    }
}   
