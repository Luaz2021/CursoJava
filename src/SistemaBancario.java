
import java.util.Scanner;

public class SistemaBancario {
    public static void main(String[] args) {
        System.out.println("****Bienvendio al Sitema Bancario****");
        Scanner sc = new Scanner(System.in);

        System.out.println("Deseas salir del sistema (true o false)? )");
        var salirSitema = Boolean.parseBoolean(sc.nextLine());

        //Verificamos (aplicando la logica inversa)
        if(!salirSitema){
            System.out.println("Continuamos dentro del sistema");
        }else{
            System.out.println("Saliendo del sistema");
        }


    }
}
