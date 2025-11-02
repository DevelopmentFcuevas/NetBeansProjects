package vt15;

class Ejecuta_Convertidor{
    
    public static void main(String[] argumentos){
        ConvertidorMayusculaMinuscula convertidor = new ConvertidorMayusculaMinuscula();
        
        String args1[] = {"Avila", "Burgos", "León", "Palencia", "Salamanca", "Segovia", "Soria", "Valladolid", "Zamora"};
        convertidor.aMayusculas(args1);
        for (int i = 0; i < args1.length; i++) {
            System.out.print(args1[i]+" ");
        }
        System.out.println("\n");
        
        convertidor.aMinusculas(args1);
        for (int i = 0; i < args1.length; i++) {
            System.out.print(args1[i]+" ");
        }
    }
}