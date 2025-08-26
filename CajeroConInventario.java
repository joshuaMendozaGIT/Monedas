/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package monedav2;
import java.util.Random;

public class CajeroConInventario extends Cajero {
    private int[] inventarioBilletes;
    private int[] inventarioMonedas;
    private int[] denominacionesBilletes = {500, 200, 100, 50, 20};
    private int[] denominacionesMonedas = {10, 5, 2, 1};
    private Random random;

    public CajeroConInventario() {
        super();
        this.inventarioBilletes = new int[denominacionesBilletes.length];
        this.inventarioMonedas = new int[denominacionesMonedas.length];
        this.random = new Random();
        inicializarInventarioAleatorio();
    }

    private void inicializarInventarioAleatorio() {
        // Inicializar billetes con valores aleatorios entre 0 y 10
        for (int i = 0; i < inventarioBilletes.length; i++) {
            inventarioBilletes[i] = random.nextInt(11);
        }
        
        // Inicializar monedas con valores aleatorios entre 0 y 20
        for (int i = 0; i < inventarioMonedas.length; i++) {
            inventarioMonedas[i] = random.nextInt(21);
        }
    }

    public String realizarCambioConInventario(int cantidad) {
        int cantidadRestante = cantidad;
        StringBuilder resultado = new StringBuilder();
        resultado.append("Solicitud: ").append(cantidad).append(" euros\n");
        
        // Arrays para contar cuántos billetes y monedas usaremos
        int[] billetesUsados = new int[denominacionesBilletes.length];
        int[] monedasUsadas = new int[denominacionesMonedas.length];
        
        // Procesar billetes
        for (int i = 0; i < denominacionesBilletes.length; i++) {
            if (cantidadRestante == 0) break;
            
            int denominacion = denominacionesBilletes[i];
            if (cantidadRestante >= denominacion) {
                int necesarios = cantidadRestante / denominacion;
                int disponibles = inventarioBilletes[i];
                
                if (disponibles > 0) {
                    int aUsar = Math.min(necesarios, disponibles);
                    billetesUsados[i] = aUsar;
                    cantidadRestante -= aUsar * denominacion;
                    inventarioBilletes[i] -= aUsar;
                }
            }
        }
        
        // Procesar monedas
        for (int i = 0; i < denominacionesMonedas.length; i++) {
            if (cantidadRestante == 0) break;
            
            int denominacion = denominacionesMonedas[i];
            if (cantidadRestante >= denominacion) {
                int necesarios = cantidadRestante / denominacion;
                int disponibles = inventarioMonedas[i];
                
                if (disponibles > 0) {
                    int aUsar = Math.min(necesarios, disponibles);
                    monedasUsadas[i] = aUsar;
                    cantidadRestante -= aUsar * denominacion;
                    inventarioMonedas[i] -= aUsar;
                }
            }
        }
        
        // Verificar si se pudo dar todo el cambio
        if (cantidadRestante > 0) {
            resultado.append("No se puede completar la transacción. Faltan ").append(cantidadRestante).append(" euros.\n");
            resultado.append("Se devuelve el cambio parcial:\n");
        } else {
            resultado.append("Cambio realizado con éxito:\n");
        }
        
        // Agregar billetes al resultado
        for (int i = 0; i < billetesUsados.length; i++) {
            if (billetesUsados[i] > 0) {
                resultado.append(billetesUsados[i]).append(" billete(s) de ").append(denominacionesBilletes[i]).append("\n");
            }
        }
        
        // Agregar monedas al resultado
        for (int i = 0; i < monedasUsadas.length; i++) {
            if (monedasUsadas[i] > 0) {
                resultado.append(monedasUsadas[i]).append(" moneda(s) de ").append(denominacionesMonedas[i]).append("\n");
            }
        }
        
        return resultado.toString();
    }

    public String mostrarInventario() {
        StringBuilder inventario = new StringBuilder();
        inventario.append("Inventario actual:\n");
        
        inventario.append("Billetes:\n");
        for (int i = 0; i < inventarioBilletes.length; i++) {
            inventario.append("  ").append(denominacionesBilletes[i]).append(" euros: ").append(inventarioBilletes[i]).append("\n");
        }
        
        inventario.append("Monedas:\n");
        for (int i = 0; i < inventarioMonedas.length; i++) {
            inventario.append("  ").append(denominacionesMonedas[i]).append(" euros: ").append(inventarioMonedas[i]).append("\n");
        }
        
        return inventario.toString();
    }
}