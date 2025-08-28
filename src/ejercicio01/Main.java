package ejercicio01;

public class Main {
    public static void main(String[] args) throws Exception {
        // línea de comentario
        // tipos de datos primitivos
        // declarar variables e incializar
        int numeroA = 3;
        double numeroB = 5.2;
        boolean bandera = true;
        char caracter = '$';

        // variable de tipo Clase
        String mensaje01 = "Las variables son: ";
        String mensaje02 = " que es un número entero";
        
        double longitudDeLaCadena = mensaje01.length();

        System.out.println(mensaje01+numeroA+mensaje02+" y el tamaño del mensaje es: "+longitudDeLaCadena);
    
    }
    
}
