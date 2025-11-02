package com.exceptions.example;

public class Division  {
    public static void main(String[] arguments) {
        int[] argumentos = {21, 0};
        
        if (argumentos.length == 2) {
            int resultado = 0;
            try {
                //declaraciones que pueden causar la excepcion.
                resultado = Integer.parseInt(Integer.toString(argumentos[0]) ) / Integer.parseInt(Integer.toString(argumentos[1]) );
                System.out.println(argumentos[0] + " dividido por "+ argumentos[1] + " igual a " + resultado);
            } catch (NumberFormatException e) {
                //que hacer cuando la excepcion ocurre
                System.out.println("Ambos argumentos deben ser números.");
                throw e;//no solo muestra el mensaje sino tambien el error informa
            } catch (ArithmeticException e) {
                 //que hacer cuando la excepcion ocurre
                System.out.println("Error: " + e.getMessage());
                throw e;//no solo muestra el mensaje sino tambien el error informa
            }
            finally {
                //declaraciones que se ejecutan siempre
                System.out.println("El bloque try-catch ha finalizado. Se ejecuta siempre finally");
            }
        }
    }
}
