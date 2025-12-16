public class NumerosParesCicloFor {
    public static void main(String[] args) {
        System.out.println("Números Pares");

        for (var contador = 1; contador <= 20; contador++) {
            if (contador % 2 == 0) {
                System.out.println("Número par: " + contador);
            }
        }
    }
}
