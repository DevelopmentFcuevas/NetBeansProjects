package com.exceptions.example;

public class Sumador {
    
    public static void main(String[] arguments) {
        float sum = 0;
        int[] argumentos = {23, 54, 34};
        
        for (int i = 0; i < argumentos.length; i++) {
            sum = sum + Float.parseFloat(Integer.toString(argumentos[i]));
        }
        
        System.out.println("Esos números suman un total de: " + sum);
    }
}
