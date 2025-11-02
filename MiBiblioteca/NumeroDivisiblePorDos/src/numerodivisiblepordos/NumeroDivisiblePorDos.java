package numerodivisiblepordos;

import javax.swing.JOptionPane;

public class NumeroDivisiblePorDos {
    /*
        https://www.discoduroderoer.es/ejercicios-propuestos-y-resueltos-basicos-java/
        6) Lee un número por teclado e indica si es divisible entre 2 (resto = 0). Si no lo es, también debemos indicarlo.
    */
    public static void main(String[] args) {
        String numero;
        numero = JOptionPane.showInputDialog("Ingrese un numero");
        if (Integer.parseInt(numero) % 2 == 0) {
            System.out.println("El numero ingresado es divisible entre dos(2)");
        } else {
            System.out.println("El numero ingresado NO es divisible entre dos(2)");
        }
    }
    
}
