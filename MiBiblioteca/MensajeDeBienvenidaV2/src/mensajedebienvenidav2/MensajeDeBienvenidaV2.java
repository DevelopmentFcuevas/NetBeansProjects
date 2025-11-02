package mensajedebienvenidav2;

import javax.swing.JOptionPane;

public class MensajeDeBienvenidaV2 {
    /*
        https://www.discoduroderoer.es/ejercicios-propuestos-y-resueltos-basicos-java/
        
        4) Modifica la aplicación anterior, para que nos pida el nombre que 
        queremos introducir (recuerda usar JOptionPane).
    */
    public static void main(String[] args) {
        String nombre;
        //nombre = "Francisco";
        nombre = JOptionPane.showInputDialog("Ingrese Nombre");
        System.out.println("Bienvenido " + nombre);
    }
    
}
