import java.util.Scanner;

public class Arreglos {
    public static void main(String[] args) {
        /*/Arreglo
        //Declaramos un arreglo 
        int [] enteros;
        // Inicializamos el arreglo
        enteros = new int [3];
        //Declarar e inicializar en una sola linea
        int [] numeros = new int [2];
        */

        /*/Arreglos 
        var enteros = new int [5];
        // Modificar valores del arreglo
        enteros [0] = 10;
        enteros [1] = 20;
        enteros [2] = 30;
        enteros [3] = 40;
        enteros [4] = 50;
        //Leer valores del arreglo
        System.out.println("Valor en la posicion 0: " + enteros [0]);
        */


        /*/Arreglos
        var enteros = new int[]{10,20,30,40,50};
        for (int i = 0; i < enteros.length; i++) {
            System.out.println("Valor en la posicion " + i + ": " + enteros [i]);
        }
        */

        //Introducir valores en un arreglo con un ciclo
        var consola = new Scanner(System.in);

        //Declarar e inicializar el arreglo
        System.out.println("Proporciona el tamano del arreglo: ");
        var largoArreglo = Integer.parseInt(consola.nextLine());
        // Creamos de manera dinamica el arreglo
        var enteros = new int [largoArreglo];
        // Solicitar los valores para el arreglo
        for (int i = 0; i < enteros.length; i++) {
            System.out.println("Proporciona el valor para la posicion " + i + ": ");
            enteros [i] = Integer.parseInt(consola.nextLine());
        }

        for (int i = 0; i < enteros.length; i++) {
            System.out.println("Valor en la posicion " + i + ": " + enteros [i]);
        }
        consola.close();
        
    }
}
