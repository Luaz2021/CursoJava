import java.util.Scanner;

public class MatricesJava {
    public static void main(String[] args) {
        /*/ Definimos una matriz 
        // Modificar los valores de la matriz
        matriz[0][0] = 100;
        matriz[0][1] = 200;
        matriz[0][2] = 300;
        matriz[1][0] = 400;
        matriz[1][1] = 500;
        matriz[1][2] = 600;
        // Imprimir los valores de la matriz
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
        */

        // Introducir valores a una matriz
        int renglones , columnas;
        var cs = new Scanner(System.in);
        //Definir las matriz
        System.out.print("Propociona los renglones de la matriz: ");
        renglones = Integer.parseInt(cs.nextLine());
        System.out.print("Propociona las columnas de la matriz: ");
        columnas = Integer.parseInt(cs.nextLine());

        var matriz = new int[renglones][columnas];

        //Solicitar los valores de la matriz
        for (var ren=0; ren < renglones; ren++){
            for (var col=0; col < columnas; col++){
                System.out.print("Proporciona el valor de la posicion [" + ren + "][" + col + "]: ");
                matriz[ren][col] = Integer.parseInt(cs.nextLine());
            }
        }
        //Imprimir los valores de la matriz
        for (var ren=0; ren < renglones; ren++){
            for (var col=0; col < columnas; col++){
                System.out.print(matriz[ren][col] + " ");
            }
            System.out.println();
        }
    }
}
