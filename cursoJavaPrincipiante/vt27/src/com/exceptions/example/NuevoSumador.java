package com.exceptions.example;

public class NuevoSumador {
    public static void main(String[] arguments) {
        float sum = 0;
        int[] argumentos = {23, 54, 34};
        
        for (int i = 0; i < argumentos.length; i++) {
            try {
                sum = sum + Float.parseFloat(Integer.toString(argumentos[i]));
            } catch (NumberFormatException e) {
                System.out.println(argumentos[i] + " no es un número.");
            }
            
        }
        
        System.out.println("Esos números suman un total de " + sum);
        
    }
}
