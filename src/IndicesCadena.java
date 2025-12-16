public class IndicesCadena {

    public static void main(String[] args) {
        //Manejo de indices en una cadena
        var cadena1 = "Hola Mundo";

        //Recuperar el primer caracter
        var primerCaracter = cadena1.charAt(0); // Recupera el caracter de H 
        System.out.println("primerCaracter = " + primerCaracter);
        //Recuperar el ultimo caracter
        var ultimoCaracter = cadena1.charAt(cadena1.length() - 1);  // Recupera el caracter de o
        System.out.println("ultimoCaracter = " + ultimoCaracter);
        //Recuperar valor 5 
        var valor5 = cadena1.charAt(5); // Recuperar el valor 5
        System.out.println("valor5 = " + valor5);
    }
}
