package monedav2;
import java.util.Scanner;

public class Moneda {
   public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        CajeroConInventario cajero = new CajeroConInventario();
        
        System.out.println("CAJERO AUTOMÁTICO CON INVENTARIO ALEATORIO");
        System.out.println("===========================================");
        System.out.println(cajero.mostrarInventario());
        System.out.println("Ingresa la cantidad a cambiar (0 para terminar):");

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

            String resultado = cajero.realizarCambioConInventario(cantidad);
            System.out.println(resultado);
            System.out.println(cajero.mostrarInventario());
        }
        
        leer.close();
    }
}