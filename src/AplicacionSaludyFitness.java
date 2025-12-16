public class AplicacionSaludyFitness {
    public static void main(String[] args) {
        System.out.println("*** SALUD Y FITNESS***");

        // Constantes 
        final var META_PASOS_DIARIOS = 10000;
        final var CALORIAS_POR_PASO = 0.04;

        //Pedimos los valores al usuario
        var cs = new java.util.Scanner(System.in);

        System.out.print("Cual es tu nombre: ");
        var nombre = cs.nextLine();

        System.out.print("Cuantos pasos has caminado hoy: ");
        var pasosDiarios = Integer.parseInt(cs.nextLine());

        // Verificar si el usuario alcanzo la meta diaria

        var metaAlcanzada = (pasosDiarios >= META_PASOS_DIARIOS) ? "Si ;)" : "No ;(";

        // Calculamos las calorias quemadas

        var caloriasQuemadas = pasosDiarios * CALORIAS_POR_PASO;


        //Mostrar informacion
        System.out.printf("""
                %nUsuario:                      %s
                Pasos dados hoy:                %d
                Calorias quemadas:              %.2f kcal
                Meta de pasos diario alcanzada: %s
                ====================================
                La meta de pasos diarios es de: %d pasos
                """,nombre, pasosDiarios, caloriasQuemadas, metaAlcanzada, META_PASOS_DIARIOS);
    }
}
