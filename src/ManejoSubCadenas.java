public class ManejoSubCadenas {
    public static void main(String[] args) {
        // Tema de subcadenas
        var cadena1 = "Hola Mundo";
        System.out.println("cadena1 = " + cadena1);
        // Subcadena

        var Subcadena1 = cadena1.substring(0,4);
        System.out.println("Subcadena1 = " + Subcadena1); 

        var Subcadena2 = cadena1.substring(5);
        System.out.println("Subcadena2 = " + Subcadena2); 

        var Subcadena3 = cadena1.substring(5, 10);
        System.out.println("Subcadena3 = " + Subcadena3); 


    }
}
