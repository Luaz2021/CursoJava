public class SentenciasDecision {
    public static void main(String[] args) {
        //Uso de la sentencia if
        var edad = 30;
        if(edad >= 18){
            System.out.println("Es mayor de edad");
        }if (edad >= 13 && edad < 18) {
            System.out.println("Es adolescente");
            
        } else {
            System.out.println("Es menor de edad");
        }
    }
}
