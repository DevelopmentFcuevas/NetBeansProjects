package vt45;

import java.io.BufferedReader;
import java.io.FileReader;

public class LeerArchivo {
    public static void main(String[] args) throws Exception {
        
        FileReader archivo = new FileReader("C:\\mitocode\\prueba.txt");
        BufferedReader buffer = new BufferedReader(archivo);
        
        String texto;
        while((texto=buffer.readLine()) != null){
            System.out.println(texto);
        }
       
    }
}
