import java.util.InputMismatchException;
import java.util.Scanner;

public class CajeroAutomatico {
    public static void main(String[] args) {
        System.out.println("Bienvenido al Cajero Automático");

        //Variables 
        Scanner sc = new Scanner(System.in);
        double saldoCuenta = 1000.0;
        boolean cerrarCajero = false;
        int opcion = 0;


        //Menu de opciones
        while(!cerrarCajero){
            System.out.print("""
                    \nSeleccione una opción:
                    1. Consultar saldo
                    2. Retirar dinero
                    3. Depositar dinero
                    4. Salir\s""");
            opcion = validarOpcion(opcion, sc);

            switch(opcion){
                case 1 -> consultarSaldo(saldoCuenta); 
                case 2 -> saldoCuenta = retirarDinero(saldoCuenta, sc);
                case 3 -> saldoCuenta = depositarDinero(saldoCuenta, sc);
                case 4 -> {
                    System.out.println("Gracias por usar el Cajero Automático. ¡Hasta luego!");
                    cerrarCajero = true;
                }
                default -> {
                    System.out.println("Opción inválida. Por favor, seleccione una opción válida (1-4).");
                }
            }
        }
        sc.close();
        
    }

    static int validarOpcion(int opcion, Scanner mensaje){
        
        int numero = 0;
        boolean valido = false;

        do { 
            try {
                numero = mensaje.nextInt();
                mensaje.nextLine();
                if (numero > 0) {
                    valido = true;
                }else{
                    System.out.println("Ingrese una opción válida:");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Por favor, ingrese un número entero.");
                mensaje.nextLine();
            }

        } while (!valido);
        return numero;
    }
    static void consultarSaldo(double saldoCuenta){
        System.out.printf("Su saldo actual es: $%.2f%n", saldoCuenta );
    }
    static double retirarDinero(double saldoCuenta, Scanner mensaje){
        System.out.println("Ingrese el monto a retirar:");
        double montoRetiro = mensaje.nextDouble();
        if(montoRetiro > saldoCuenta){
            System.out.println("Fondos insuficientes para realizar el retiro.");
            return saldoCuenta;
        } else {
            saldoCuenta -= montoRetiro;
            System.out.printf("Retiro exitoso. Su nuevo saldo es: $%.2f%n", saldoCuenta);
            return saldoCuenta;
        }
    }
    static double depositarDinero(double saldoCuenta, Scanner mensaje){
        System.out.println("Ingrese el monto a depositar:");
        double montoDeposito = mensaje.nextDouble();
        saldoCuenta += montoDeposito;
        System.out.printf("Depósito exitoso. Su nuevo saldo es: $%.2f%n", saldoCuenta);
        return saldoCuenta;
    }
}
