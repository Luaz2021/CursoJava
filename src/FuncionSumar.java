public class FuncionSumar {
    // Definimos la funcion de sumar

    static int sumar(int a, int b) {
        var resultado = a + b;
        return resultado;
    }

    public static void main(String[] args) {
        int suma = sumar(5, 7);
        System.out.println("La suma es: " + suma);
    }
}
