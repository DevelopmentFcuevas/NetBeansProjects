package numeroentablaascii;

import javax.swing.JOptionPane;

public class NumeroEnTablaASCII {

    public static void main(String[] args) {
        System.out.println("***********TABLA ASCII***********");
        for (int c = 32; c < 128; c++) {
           System.out.println(c + ": " + (char)c); 
        }
        System.out.println("*********************************");
        
        String numeroIngresado = JOptionPane.showInputDialog("Ingrese un numero para verificar en la tabla ASCII");
        
        char valorConvertido = (char) Integer.parseInt(numeroIngresado);
        
       System.out.println("El Caracter al que pertenece en la tabla ASCII es: " + valorConvertido);
         
    }
    
}
