package vt45;

import java.io.File;

public class Vt45 {

    public static void main(String[] args) throws Exception {
        
        File archivo = new File("C:\\mitocode\\prueba.txt");
        boolean respuesta = archivo.exists();
        System.out.println(respuesta);
        
        //crear nuevo directorio
        File archivo2 = new File("C:\\mitocode\\miDirectorio");
        boolean respuesta2 = archivo2.mkdir();
        System.out.println(respuesta2);
        
        //crear varios directorios
       File archivo3 = new File("C:\\mitocode\\miDirectorio\\java1\\java2");
        boolean respuesta3 = archivo3.mkdirs();
        System.out.println(respuesta3);
        
    }
    
}
