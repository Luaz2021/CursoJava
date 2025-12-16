public class SumaDiagonalMatriz {
    public static void main(String[] args) {
        System.out.println("sumaDiagonalMatriz");

        int[][] matriz = {
                { 100, 200, 300 },
                { 400, 500, 600 },
                { 700, 800, 900 }
        };

        // Suma diagonal principal
        int sumaDiagonalPrincipal = 0;
        for (int i = 0; i < matriz.length; i++) {
            sumaDiagonalPrincipal += matriz[i][i];
        }
        System.out.println("Suma diagonal principal: " + sumaDiagonalPrincipal);

        // Suma diagonal inversa
        int sumaDiagonalInversa = 0;
        for (int i = 0; i < matriz.length; i++) {
            sumaDiagonalInversa += matriz[i][matriz.length - 1 - i];
        }
        System.out.println("Suma diagonal inversa: " + sumaDiagonalInversa);

    }
}
