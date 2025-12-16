public class BuscarSubcadenas {

    public static void main(String[] args) {
        // Tema de subcadenas
        // indexof / Devuelve el indice de la primera aparicion de la subcadena 
        var cadena1 = "Hola Mundo";
        // subcadena a buscar HOLA

        var indice1 = cadena1.indexOf("Hola");
        System.out.println("indice1 = " + indice1);

        //lastIndexof - Devuelve el indice de la ultima aparicion de la subcadena 
        // Subcadena Mundo

        var indice2 = cadena1.lastIndexOf("Mundo");
        System.out.println("indice2 = " + indice2);

        // subcadena no encontrada devuelve -1 

        var indice3 = cadena1.indexOf("Java");
        System.out.println("indice3 = " + indice3);

    }
}
