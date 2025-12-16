public class OperadoresAritmeticos {
    public static void main(String[] args) {
        System.out.println("****Operadores Aritmeticos****");
        double a = 5, b = 3, resultado;

        //Suma 
        resultado = a + b;
        System.out.printf("La suma de %.2f + %.2f = %.2f",a,b,resultado);
        //Resta
        resultado = a - b;
        System.out.printf("\nLa resta de %.2f - %.2f = %.2f",a,b,resultado);
        //Multiplicacion
        resultado = a * b;
        System.out.printf("\nLa multiplicacion de %.2f * %.2f = %.2f",a,b,resultado); 
        //Division
        resultado = a / b;
        System.out.printf("\nLa division de %.2f / %.2f = %.2f",a,b,resultado);
        //Modulo
        resultado = a % b;
        System.out.printf("\nEl modulo de %.2f %% %.2f = %.2f",a,b,resultado);

    }
}
