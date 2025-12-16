public class ImprimirnumeroPares1al20 {
    public static void main(String[] args) {
        int numero = 1;
        while (numero <= 20) {
            if (numero % 2 == 0) {
                System.out.println("Contador de números pares: " + numero);
            }
            numero++;
        }
    }
}
