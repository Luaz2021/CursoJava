public class ValorPositivo {
    public static void main(String[] args) {
        System.out.println("****Valor Positivo****");

        var consola = new java.util.Scanner(System.in);
        System.out.println("Proporciona un numero");
        var numero = Integer.parseInt(consola.nextLine());
       
        if (numero > 0) {
            System.out.println("El numero es positivo");
        }else if (numero < 0) {
            System.out.println("El numero es negativo");
        }
        else {
            System.out.println("El numero es negativo");
        }
    
    }
}
