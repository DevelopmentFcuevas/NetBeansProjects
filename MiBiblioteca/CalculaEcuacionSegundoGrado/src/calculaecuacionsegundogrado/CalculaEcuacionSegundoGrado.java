package calculaecuacionsegundogrado;

import javax.swing.JOptionPane;

public class CalculaEcuacionSegundoGrado {
    /*
        https://www.discoduroderoer.es/ejercicios-propuestos-y-resueltos-basicos-java/
        14) Realiza una aplicación que nos calcule una ecuación de segundo 
        grado. Debes pedir las variables a, b y c por teclado y comprobar 
        antes que el discriminante (operación en la raíz cuadrada). Para la 
        raíz cuadrada usa el método sqlrt de Math. Te recomiendo que uses 
        mensajes de traza.
    */
    public static void main(String[] args) {
        String terminoA, terminoB, terminoC;
        int a, b, c;
        
        terminoA = JOptionPane.showInputDialog("Ingrese valor para el termino a");
        terminoB = JOptionPane.showInputDialog("Ingrese valor para el termino b");
        terminoC = JOptionPane.showInputDialog("Ingrese valor para el termino c");
        
        a = Integer.parseInt(terminoA);
        b = Integer.parseInt(terminoB);
        c = Integer.parseInt(terminoC);
        
        double discriminante = Math.pow(b, 2) - (4*a*c);
        
        //mensaje de traza
        System.out.println("discriminante " + discriminante);
        
        if (discriminante > 0) {
            // Tambien se puede hacer por parte si lo ves más facil
            // recuerda que debes tener en cuenta la prioridad de elementos
            double x1 = ((b*(-1)) + Math.sqrt(discriminante))/(2*a);
            double x2 = ((b*(-1)) - Math.sqrt(discriminante))/(2*a);
  
            System.out.println("El valor de x1 es " + x1 + " y el valor de x2 es " + x2);
        } else {
            System.out.println("El discriminante es negativo");
        }
        
    }
    
}
