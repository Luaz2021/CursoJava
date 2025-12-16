public class PalabraBreakContinue {
    public static void main(String[] args) {
        // Ejemplo de uso de break y continue en un ciclo for
        for (int i = 1; i <= 10; i++) {
            // Si i es igual a 5, saltar a la siguiente iteración
            if (i == 5) {
                continue;
            }
            // Si i es igual a 8, salir del ciclo
            if (i == 8) {
                break;
            }
            System.out.println("El valor de i es: " + i);
        }
    }
}
