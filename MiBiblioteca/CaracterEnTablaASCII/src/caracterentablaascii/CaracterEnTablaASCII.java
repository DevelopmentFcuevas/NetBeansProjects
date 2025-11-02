package caracterentablaascii;

import javax.swing.JOptionPane;

public class CaracterEnTablaASCII {
    /*
        https://www.discoduroderoer.es/ejercicios-propuestos-y-resueltos-basicos-java/
        8) Modifica el ejercicio anterior, para que en lugar de pedir un 
        número, pida un carácter (char) y muestre su código en la tabla ASCII.
    */
    public static void main(String[] args) {
        System.out.println("***********TABLA ASCII***********");
        for (int c = 32; c < 128; c++) {
           System.out.println(c + ": " + (char)c); 
        }
        System.out.println("*********************************");
        
        String caracterIngresado = JOptionPane.showInputDialog("Ingrese un Caracter para verificar en la tabla ASCII");
        
        char valorConvertido = caracterIngresado.charAt(0);
        int codigoASCII = (int)valorConvertido;
        
       System.out.println("El Numero al que pertenece en la tabla ASCII es: " + codigoASCII);
    }
    
}
