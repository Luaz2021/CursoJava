public class CaracteresEspeciales {
    public static void main(String[] args) {
        // Caracteres especiales
        // \n - imprimir un salto de linea 
        var cadena1 = "Hola \n mundo";
        System.out.println("cadena1 = " + cadena1);

        // \t - imprimir un tabulador
        var cadena2 = "\t Hola \t mundo";
        System.out.println("cadena2 = " + cadena2); 

        // \'' es agregar una comilla simple
        var cadena3 = "Hola\' mundo";
        System.out.println("cadena3 = " + cadena3);

        // \\" agrega una comilla doble
        var cadena4 = "Hola\" mundo";
        System.out.println("cadena4 = " + cadena4);

        //  \\ caracter diagonal invertida 
        var cadena5 = "Hola \\ Mundo";
        System.out.println("cadena5 = " + cadena5);
       



    }
}
