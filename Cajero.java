package monedav2;

public class Cajero {
    private int cantidad;
    private int[] billetes = {500, 200, 100, 50, 20};
    private int[] monedas = {10, 5, 2, 1};
    private int[] contadorBilletes = new int[5];
    private int[] contadorMonedas = new int[4];

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public void calcularCambio() {
        int cantidadRestante = cantidad;
        
        // Calcular billetes
        for (int i = 0; i < billetes.length; i++) {
            contadorBilletes[i] = ca0ntidadRestante / billetes[i];
            cantidadRestante %= billetes[i];
        }
        
        // Calcular monedas
        for (int i = 0; i < monedas.length; i++) {
            contadorMonedas[i] = cantidadRestante / monedas[i];
            cantidadRestante %= monedas[i];
        }
    }

    public String getResultado() {
        StringBuilder resultado = new StringBuilder();
        
        // Agregar billetes al resultado
        for (int i = 0; i < billetes.length; i++) {
            if (contadorBilletes[i] > 0) {
                resultado.append(contadorBilletes[i])
                        .append(" billete(s) de ")
                        .append(billetes[i])
                        .append("\n");
            }
        }
        
        // Agregar monedas al resultado
        for (int i = 0; i < monedas.length; i++) {
            if (contadorMonedas[i] > 0) {
                resultado.append(contadorMonedas[i])
                        .append(" moneda(s) de ")
                        .append(monedas[i])
                        .append("\n");
            }
        }
        
        return resultado.toString();
    }
}