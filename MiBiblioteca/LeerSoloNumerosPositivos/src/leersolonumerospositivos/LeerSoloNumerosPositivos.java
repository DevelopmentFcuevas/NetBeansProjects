package leersolonumerospositivos;

import javax.swing.JOptionPane;

public class LeerSoloNumerosPositivos {
    /*
        https://www.discoduroderoer.es/ejercicios-propuestos-y-resueltos-basicos-java/
        15) Lee un número por teclado y comprueba que este numero es mayor 
        o igual que cero, si no lo es lo volverá a pedir (do while), después 
        muestra ese número por consola.
    */
    public static void main(String[] args) {
        String numeroIngresado;
        do {
            numeroIngresado = JOptionPane.showInputDialog("Ingrese un valor numerico mayor a cero(0)");
        } while (Integer.parseInt(numeroIngresado) > 0);
        
        System.out.println("Ultimo numero ingresado: " + Integer.parseInt(numeroIngresado));
    }
    
}
