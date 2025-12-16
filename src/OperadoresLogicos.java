public class OperadoresLogicos {
    public static void main(String[] args) {
        System.out.println("****Operadores Logicos****");
        boolean a = true, b = false;

        // and (regresa true si ambos valores son true)
        var resultado = a && b;
        System.out.println("a && b = " + resultado);
        // or (regresa true si al menos uno de los valores es true)
        resultado = a || b;
        System.out.println("a || b = " + resultado);
        // not (regresa el valor contrario)
        resultado = !a;
        System.out.println("!a = " + resultado);


    }
}
