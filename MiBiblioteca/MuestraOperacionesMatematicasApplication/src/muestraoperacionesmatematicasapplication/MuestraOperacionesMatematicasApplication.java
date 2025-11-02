package muestraoperacionesmatematicasapplication;

public class MuestraOperacionesMatematicasApplication {
    /*
    * https://www.discoduroderoer.es/ejercicios-propuestos-y-resueltos-basicos-java/
    * 1) Declara dos variables numéricas (con el valor que desees) 
    * muestra por consola la suma, resta, multiplicación, división 
    * y módulo (resto de la división).
    */
    public static void main(String[] args) {
        //Bloque de declaracion de variables
        int variable1;
        int variable2;
        int suma;
        int resta;
        int multiplicacion;
        int division;
        int modulo;
        
        //Asignacion de valores de prueba
        variable1 = 100;
        variable2 = 50;
        
        /* Se realizan las operaciones */
        suma = variable1 + variable2;
        resta = variable1 - variable2;
        multiplicacion = variable1 * variable2;
        division = variable1 / variable2;
        modulo = variable1 % variable2;
        
        System.out.println("La suma es: " + suma);
        System.out.println("La resta es: " + resta);
        System.out.println("La multiplicacion es: " + multiplicacion);
        System.out.println("La division es: " + division);
        System.out.println("El modulo es: " + modulo);
        
    }
    
}
