import java.util.Date;

import ejercicio01.Main;

public class App {
    public static void main(String[] args) throws Exception {
        // Java es fuertemenete TIPADO
        System.out.println("Hello, IES 6 INFORMATICA!");

        Main main;

        // definición e inicialización
        // primitivos
        int numeroA = 10;
        int numeroB = 5;
        double numeroD = 4.2;
        boolean bandera = true;
        char caracter = 'C';

        // tipo objeto
        Date fecha;

        numeroA = 30;

        String numeroC = "20";

        System.out.println("La SUMA de los numeros es: " + (numeroA + numeroC));
    }
}
