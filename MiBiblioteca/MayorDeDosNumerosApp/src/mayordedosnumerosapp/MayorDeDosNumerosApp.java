package mayordedosnumerosapp;

public class MayorDeDosNumerosApp {
    /*
        https://www.discoduroderoer.es/ejercicios-propuestos-y-resueltos-basicos-java/
        2) Declara 2 variables numéricas (con el valor que desees), he 
        indica cual es mayor de los dos. Si son iguales indicarlo 
        también. Ves cambiando los valores para comprobar que funciona.
    */
    public static void main(String[] args) {
        //Declaracion de variables.
        int numero1 = 10;
        int numero2 = 5;
        
        if (numero1 > numero2) {
            System.out.println("El mayor es: " + numero1);
        } else if(numero1 == numero2) {
            System.out.println("Los numeros son iguales: " + numero1 + numero2);
        } else {
            System.out.println("El mayor es: " + numero2);
        }
    }
    
}
