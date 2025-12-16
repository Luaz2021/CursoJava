public class AcumuladorSuma {
    public static void main(String[] args) {
        System.out.println("**Suma Acumulativa**");

        final var MAXIMO  = 15;
        var AcumuladorSuma = 0;

        //Iterar los valores

        var numero = 1;

        while (numero <= MAXIMO) {
            // Imprimir lo que va a sumar 
            System.out.println("Sumando: " + AcumuladorSuma+ " + " + numero);


            //Realizar la suma acumulativa
            AcumuladorSuma += numero++;// acumulador = acumulador + numero

            //Suma parcial acumulada 
            System.out.println("Suma Parcial: " + AcumuladorSuma + "\n");
        }
        System.out.println("Suma de los primeros " + MAXIMO + " numeros es: " + AcumuladorSuma);

        
    }
}
