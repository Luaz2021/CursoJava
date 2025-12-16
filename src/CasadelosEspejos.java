import java.util.Scanner;

public class CasadelosEspejos {
    public static void main(String[] args) {
        System.out.println("***Bienvenido a la casa de los espejos***");

        var consola = new Scanner(System.in);

        System.out.print("Que edad tienes?: ");
        var edad = Integer.parseInt(consola.nextLine());

        System.out.print("Tienes miedo a la oscuridad (true o false)?: ");
        var tienesMiedoOscuridad = Boolean.parseBoolean(consola.nextLine());

        //Verificacion
        if (!tienesMiedoOscuridad && edad >= 10) {
            System.out.println("Puedes entrar a la casa de los espejos");
        } else {
            System.out.println("No puedes entrar a la casa de los espejos");
        }
        consola.close();
    }
}
