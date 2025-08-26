package monedav2;
import java.util.Scanner;

public class Moneda {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        Cajero cajero = new Cajero();
        
        System.out.println("Ingresa los euros a transformar");
        System.out.println("Nota: Deben ser enteros positivos");
        System.out.println("Ingresa 0 para terminar");

        while (true) {
            int cantidad = leer.nextInt();
            
            if (cantidad == 0) {
                System.out.println("Terminando el programa...");
                break;
            }
            
            if (cantidad < 0) {
                System.out.println("Por favor ingresa un valor positivo.");
                continue;
            }

            cajero.setCantidad(cantidad);
            cajero.calcularCambio();
            System.out.println("Desglose para " + cantidad + " euros:");
            System.out.print(cajero.getResultado());
        }
        
        leer.close();
    }
}