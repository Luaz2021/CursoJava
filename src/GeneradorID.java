
import java.util.Random;
import java.util.Scanner;

public class GeneradorID {
public static void main(String[] args) {
    Scanner consola = new Scanner(System.in);
    Random  random = new Random();
    
    System.out.println("Generador de ID unico");

    System.out.println("Cual es tu nombre");
    var nombre = consola.nextLine().toUpperCase();

    var nombreChar = nombre.substring(0,2).toUpperCase();

    System.out.println("Cual es tu apellido");
    var apellido = consola.nextLine();

    var apellidoChar = apellido.substring(0,2).toUpperCase();

    System.out.println("Cual es tu año de nacimiento");
    var año = Integer.parseInt(consola.nextLine());
    var añoChar = String.valueOf(año).substring(2,4);

    var numeroAleatorio = random.nextInt(9999)+1; 

    System.out.printf("""
                        Hola %s,
                       \tTu nuevo numero de identificacion (ID) generado por el sistema es:
                       \t%s%s%s%04d 
                       \tFelicidades!
                        """,nombre,nombreChar,apellidoChar,añoChar,numeroAleatorio);

}
}
