package vt10;

import java.util.Scanner;

public class Vt10 {

    public static void main(String... mitocode) {
       
        Scanner input = new Scanner(System.in);

        System.out.println("Cual es tu nombre");

        String nombre = input.next(); //captura lo que el usuario escribio.

        System.out.println("Ingresa un numero");

        int numero = input.nextInt();

        System.out.println("Tu nombre es "+nombre + " el numero ingresado es " + numero);
        
    }

}
