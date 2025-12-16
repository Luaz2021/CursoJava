public class RemplazarSubcadenas {
        public static void main(String[] args) {
            // Remplazar subcadenas 

            var cadena = "Hola Mundo";
            System.out.println("cadena = " + cadena);

            // Remplazar MUNDO por a Todos

            var nuevaCadena = cadena.replace("Mundo", "a Todos");
            System.out.println("nuevaCadena = " + nuevaCadena);

            // Remplazar HOLA por ADIOS

            nuevaCadena = cadena.replace("Hola", "Saludos");
            System.out.println("nuevaCadena = " + nuevaCadena); 

        }
}
