package vt37;

import java.util.ArrayList;
import java.util.List;

public class Vt37 {

    public static void main(String[] args) {
        long inicio1 = System.currentTimeMillis();
        List<Integer> lista = new ArrayList();
        lista.add(1); //1 procesador 1 bloque
        lista.add(2); //1 procesador 1 bloque
        lista.add(3); //1 procesador 1 bloque
        lista.add(4); //1 procesador 1 bloque
        lista.add(5); //1 procesador 1 bloque
        long fin1 = System.currentTimeMillis();
        System.out.println(fin1-inicio1);
        
        long inicio2 = System.currentTimeMillis();
        List<Integer> lista2 = new ArrayList(5);
        //1 procesador 5 bloques
        lista2.add(1); //a cada bloque
        lista2.add(2); 
        lista2.add(3); 
        lista2.add(4);
        lista2.add(5); 
        long fin2 = System.currentTimeMillis();
        System.out.println(fin2-inicio2);
    }
    
}
