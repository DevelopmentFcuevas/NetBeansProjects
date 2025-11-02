package calculapreciomasiva;

import javax.swing.JOptionPane;

public class CalculaPrecioMasIVA {
    /*
        https://www.discoduroderoer.es/ejercicios-propuestos-y-resueltos-basicos-java/
    
        9) Lee un número por teclado que pida el precio de un producto (puede 
        tener decimales) y calcule el precio final con IVA. El IVA sera 
        una constante que sera del 21%.
    */
    
    private static final double PORCENTAJE_IVA = 1.21;
    
    public static void main(String[] args) {
        String precioProducto = JOptionPane.showInputDialog("Ingrese el precio de un producto");
        
        //Pasamos el String a double
        double precio = Double.parseDouble(precioProducto);
 
        //Obtenemos el precio final (precio+(precio*IVA))
        double precioMasIVA = precio + (precio * PORCENTAJE_IVA);
        
        System.out.println("El precio final mas IVA es: " + precioMasIVA);
    }
    
}
