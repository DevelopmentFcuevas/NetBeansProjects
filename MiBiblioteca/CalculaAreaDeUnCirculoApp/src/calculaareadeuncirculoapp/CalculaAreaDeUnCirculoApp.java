package calculaareadeuncirculoapp;

import javax.swing.JOptionPane;

public class CalculaAreaDeUnCirculoApp {
    /*
        https://www.discoduroderoer.es/ejercicios-propuestos-y-resueltos-basicos-java/
        5) Haz una aplicación que calcule el área de un círculo(pi*R2). El 
        radio se pedirá por teclado (recuerda pasar de String a double con 
        Double.parseDouble). Usa la constante PI y el método pow de Math.
    */
    public static void main(String[] args) {
        Double area;
        
        String radio = JOptionPane.showInputDialog("Ingrese el radio a calcular");
        
        double elevado = Math.pow(Double.parseDouble(radio), 2);
        area = Math.PI * elevado;
        
        System.out.println("El area calculada es: " + area);
    }
    
}
