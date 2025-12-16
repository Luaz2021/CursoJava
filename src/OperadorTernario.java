public class OperadorTernario {
    public static void main(String[] args) {
        System.out.println("****Operador Ternario****");

        //Syntaxis 

        // condicion ? exp1:exp2

        //Determinar si un numero es par o no

        var numero = 4;

        var resultado = (numero % 2 == 0) ? "Es par" : "Es impar";
        System.out.println("El numero " + numero + " " + resultado);

        // Calcular si es mayor de edad 

        var edad = 17;

        var mensaje = (edad >= 18) ? "Es mayor de edad" : "Es menor de edad";
        System.out.println("\n Tienes " + edad + " años " + mensaje);


        // Valor positivo, negativo o cero(operador ternario anidado)

        numero = 10;
        resultado = (numero > 0) ? "Es positivo" : (numero < 0) ? "Es negativo" : "Es cero";
        System.out.println("\n El numero " + numero + " " + resultado);

    }
}
