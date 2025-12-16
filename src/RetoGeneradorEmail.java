public class RetoGeneradorEmail {
    public static void main(String[] args) {
        
        System.out.println("Generador de emails");
        // Nombre completo del usuario 
        var nombreCompleto = " Saul Martinez Rivas ";
        System.out.println("nombreCompleto = " + nombreCompleto);

        //Procesar o normalizar el nombre del usuario 

        //Limpiar los espacios en blanco 
        var nombreNormalizado = nombreCompleto.strip();
        //Remplazar los espacios en blanco por puntos
        nombreNormalizado = nombreNormalizado.replace(" ", ".");
        // Convertimos a minusculas 
        nombreNormalizado = nombreNormalizado.toLowerCase();
        System.out.println("nombreNormalizado = " + nombreNormalizado);

        //Datos de la empresa
        var nombreEmpresa = " Global Mentoring ";
        System.out.println("\nnombreEmpresa = " + nombreEmpresa);
        var extensionDominio = ".com.mx";

        //Limpiar los espacios en blanco y convertimos a minusculas 
        var nombreEmpresaNormalizado = nombreEmpresa.strip().replace(" ", ".").toLowerCase();
        var dominioEmailNormalizado = "@" + nombreEmpresaNormalizado + extensionDominio;
        System.out.println("dominioEmailNormalizado = " + dominioEmailNormalizado); 

        //Creamos el email final 
        var emailNormalizado = nombreNormalizado + dominioEmailNormalizado;
        System.out.println("emailNormalizado = " + emailNormalizado);



        



        
        

    }

}
