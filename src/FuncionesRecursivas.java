public class FuncionesRecursivas {
    // Mandar a imnprimir del 1 al 5 usando recursividad

    static void funcionRecursiva(int numero) {
        // Caso base
        if (numero == 1)
            System.out.print(numero + " ");
        else {
            // Caso recursivo
            funcionRecursiva(numero - 1);
            System.out.print(numero + " ");
        }
    }

    public static void main(String[] args) {
        funcionRecursiva(5);
    }
}
