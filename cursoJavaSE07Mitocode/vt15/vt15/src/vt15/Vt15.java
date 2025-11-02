package vt15;

import java.util.Scanner;

public class Vt15 {

    public static void main(String[] args) {
        
        //declaramos dos vectores, de tipo cadena y de tipo int
        String[] nombres = new String[3];//inicializamos el vector con un tamanho fijo de 3
        int[] edades = new int[3];
        
        for (int i = 0; i < 3; i++) {
            Scanner sc = new Scanner(System.in);//Para poder hacer el ingreso de los datos por teclado.
            System.out.println("Ingrese nombre: ");
            nombres[i] = sc.next();
            System.out.println("Ingrese edad: ");
            edades[i] = sc.nextInt();
        }
        
        for (int i = 0; i < 10; i++) {
            System.out.println(nombres[i] + " " + edades[i]);
        }
    }
    
}
