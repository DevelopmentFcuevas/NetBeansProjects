package vt39;

import java.util.HashMap;

public class Vt39 {

    public static void main(String[] args) {
        HashMap diccionario = new HashMap();
        diccionario.put("user", "MitoCode");
        diccionario.put("youtube", "www.youtube.com/mitocode");
        diccionario.put("facebook", "www.facebook.com/mitocode");
        
        String contenido = diccionario.get("user").toString();
        boolean respuesta = diccionario.containsKey("facebook");
        
        System.out.println(""+contenido);
        System.out.println(""+respuesta);
    }
    
}
