package muestranumerosdelunoalciendivisiblesentredosytres;

public class MuestraNumerosDelUnoAlCienDivisiblesEntreDosYTres {
    /*
        https://www.discoduroderoer.es/ejercicios-propuestos-y-resueltos-basicos-java/
        12) Muestra los números del 1 al 100 (ambos incluidos) divisibles 
        entre 2 y 3. Utiliza el bucle que desees.
    */
    public static void main(String[] args) {
        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 0) {
                System.out.println(i + " es divisible por dos(2)");
            } else if(i % 3 == 0) {
                System.out.println(i + " es divisible por tres(3)");
            }
        }
    }
    
}
