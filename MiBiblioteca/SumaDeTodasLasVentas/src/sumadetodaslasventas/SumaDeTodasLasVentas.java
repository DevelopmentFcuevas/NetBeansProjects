package sumadetodaslasventas;

import javax.swing.JOptionPane;

public class SumaDeTodasLasVentas {
    /*
        https://www.discoduroderoer.es/ejercicios-propuestos-y-resueltos-basicos-java/
        13) Realiza una aplicación que nos pida un número de ventas a 
        introducir, después nos pedirá tantas ventas por teclado como 
        número de ventas se hayan indicado. Al final mostrara la suma 
        de todas las ventas. Piensa que es lo que se repite y lo que no.
    */
    public static void main(String[] args) {
        String numeroVentas = JOptionPane.showInputDialog("Ingrese numero de ventas");
        int cantidadVentas = Integer.parseInt(numeroVentas);
        Double sumaMontoVenta = 0.0;
        
        for (int i = 0; i < cantidadVentas; i++) {
            String montoVenta = JOptionPane.showInputDialog("Ingrese Monto de la venta");
            sumaMontoVenta = sumaMontoVenta + Double.parseDouble(montoVenta);
        }
        
        System.out.println("Cantidad de ventas ingresadas " + cantidadVentas);
        System.out.println("La suma del monto de las ventas es: " + sumaMontoVenta);
    }
    
}
