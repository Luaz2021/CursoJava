public class OperadoresUnarios {
    public static void main(String[] args) {
        System.out.println("****Operadores Unarios****");
        int a = 3,b = -2, resultado = 0;
        var c = true;

        //Operador unario +
        resultado = +a;
        System.out.println("El resultado de +a = "+resultado);
        //Operador unario -
        resultado = -a;
        System.out.println("El resultado de -a = "+resultado);
        //Operador unario incremento / decremento
        //Pre-incremento
        a = 3;
        resultado = ++a; //primero se incremente el valor
        System.out.println("El resultado de ++a = "+resultado);
        System.out.println("A ya se incremento = "+a);
        //Post-incremento
        a = 3;
        resultado = a++; //primero se usa el valor y despues se incrementa
        System.out.println("El resultado de a++ = "+resultado);
        System.out.println("A ya se incremento = "+a);

        //Pre-decremento
        b = -2;
        resultado = --b; //primero se decremente el valor
        System.out.println("resultado --b = "+resultado);
        System.out.println("b ya se decremento = "+b);

        //Post-decremento
        b = -2;
        resultado = b--; //primero se usa el valor y despues se incrementa
        System.out.println("resultado b-- = "+resultado);
        System.out.println("b ya se decremento = "+b);

        
    }
}
