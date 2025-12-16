import java.util.Scanner;
public class CalculadoraSimple {
    public static void main(String[] args) {
        //Variables 
        Scanner sc = new Scanner(System.in);
        boolean cerrarCalculadora = false;

        //Menu de opciones

        while (!cerrarCalculadora) { 
            System.out.println("\n***Calculadora en Java***");
            System.out.print("""
                Operaciones que puedes realizar:
                1. Suma
                2. Resta
                3. Multiplicacion
                4. Division
                5. Salir
                Escoja una opcion:\s""");
            int opcion = validarOpcion(sc);
            
                switch (opcion) {
                    case 1 -> suma(sc) ;
                    case 2 -> resta(sc);
                    case 3 -> multiplicacion(sc);
                    case 4 -> division(sc);
                    case 5 -> {
                        System.out.println("Gracias por usar la Calculadora. ¡Hasta luego!");
                        cerrarCalculadora = true;
                    }
                    default -> {
                        System.out.println("Opción inválida. Por favor, seleccione una opción válida (1-5).");
        
                }
        }
    }
    sc.close();

    }
    //Validar numero 
    static int validarNumero(Scanner mensaje){
        int numero = 0;
        boolean valido = false;
        do { 
            try{
                String entrada = mensaje.nextLine();
                if (entrada.trim().isEmpty()) {
                    System.out.println("Error: No se puede dejar el espacio vacío.");
                    System.out.print("Ingrese el número nuevamente: ");
                    continue;
                }
                numero = Integer.parseInt(entrada);
                if (numero > 0) {
                    valido = true;
                }else{
                    System.out.println("Ingrese un número válido");
                    System.out.print("Ingrese el número nuevamente: ");
                }
            }catch(NumberFormatException e){
                System.out.println("Entrada inválida. Por favor, ingrese un número entero.");
                System.out.print("Ingrese el número nuevamente: ");
            }
        } while (!valido);
        return numero;
    }
    //Validar opcion
    static int validarOpcion(Scanner mensaje){
        int numero = 0;
        boolean valido = false;

        do { 
            try {
                String entrada = mensaje.nextLine();
                if (entrada.trim().isEmpty()) {
                    System.out.println("Error: No se puede dejar el espacio vacío.");
                    System.out.print("Escoja una opción: ");
                    continue;
                }
                numero = Integer.parseInt(entrada);
                if (numero > 0 && numero <= 5) {
                    valido = true;
                }else{
                    System.out.println("Ingrese una opción válida:");
                    System.out.print("Escoja una opción: ");
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Por favor, ingrese un número entero.");
                System.out.print("Escoja una opción: ");
            }
        } while (!valido);
        return numero;
    }
    //Operacion Suma
    static void suma(Scanner sc){
        int num1 = 0;
        int num2 = 0;
        System.out.print("Ingrese el primer número:");
        num1 = validarNumero(sc);
        System.out.print("Ingrese el segundo número:");
        num2 = validarNumero(sc);
        int resultado = num1 + num2;
        System.out.printf("El resultado de la suma es: %d%n", resultado);
    }
    //Operacion Resta
    static void resta(Scanner sc){
        int num1 = 0;
        int num2 = 0;
        System.out.print("Ingrese el primer número:");
        num1 = validarNumero(sc);
        System.out.print("Ingrese el segundo número:");
        num2 = validarNumero(sc);
        int resultado = num1 - num2;
        System.out.printf("El resultado de la resta es: %d%n", resultado);
    }   
    //Operacion Multiplicacion
    static void multiplicacion(Scanner sc){
        int num1 = 0;
        int num2 = 0;
        System.out.print("Ingrese el primer número:");
        num1 = validarNumero(sc);
        System.out.print("Ingrese el segundo número:");
        num2 = validarNumero(sc);
        int resultado = num1 * num2;
        System.out.printf("El resultado de la multiplicación es: %d%n", resultado);
    }
    //Operacion Division
    static void division(Scanner sc){
        int num1 = 0;
        int num2 = 0;
        System.out.print("Ingrese el primer número:");
        num1 = validarNumero(sc);
        System.out.print("Ingrese el segundo número:");
        num2 = validarNumero(sc);
        if (num2 != 0) {
            int resultado = num1 / num2;
            System.out.printf("El resultado de la división es: %d%n", resultado);
        } else {
            System.out.println("Error: División por cero no está permitida.");
        }
    }
}