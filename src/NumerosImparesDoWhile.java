public class NumerosImparesDoWhile {
    public static void main(String[] args) {
        System.out.println("Números Impares");
        var contador = 1;   
        do {
            if (contador % 2 != 0) {
                System.out.println("Número impar: " + contador);
            }
            contador++;
        } while (contador <= 20);
    }
}
