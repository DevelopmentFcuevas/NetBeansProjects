package vt45;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;



public class EscribirArchivo {
    
    public static void main(String[] arguments) throws IOException {
        
        FileWriter archivo = null;
        PrintWriter printer = null;
        
        try{
            //archivo = new FileWriter("C:\\mitocode\\prueba.txt");//sobreescribe el archivo
            archivo = new FileWriter("C:\\mitocode\\prueba.txt", true);
            printer = new PrintWriter(archivo);
            
            //printer.println("Escrito desde Java por MitoCode");
            printer.println("Nueva Linea Escrito desde Java por MitoCode");
        }catch(Exception ex){
            //Exception
        }finally{
            if(archivo != null){
                 archivo.close();
            }
           
        }
       
    }    
}
