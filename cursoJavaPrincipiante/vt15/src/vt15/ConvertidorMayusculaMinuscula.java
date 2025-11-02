package vt15;

class ConvertidorMayusculaMinuscula{
    
    //convierte todos los caracteres de una cadena dada a mayusculas
    void aMayusculas(String[] texto){
        for (int i = 0; i < texto.length; i++) {
            texto[i] = texto[i].toUpperCase();
        }
    }
    
    //convierte todos los caracteres de una cadena dada a minusculas
    void aMinusculas(String[] texto){
        for (int i = 0; i < texto.length; i++) {
            texto[i] = texto[i].toLowerCase();
        }
    }
    
}