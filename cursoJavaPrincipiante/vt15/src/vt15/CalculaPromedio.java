package vt15;

class CalculaPromedio{
    public static void main(String[] arguments){
        int sum = 0;
        // array de 10 elementos.
        char arrayArgs[] = {'2','5','1','8','7','3','0','9','6','7'};
        
        if (arrayArgs.length > 0) {
            for (int i = 0; i < arrayArgs.length; i++) {
                sum += Integer.parseInt( String.valueOf(arrayArgs[i]));
                System.out.println("sum:"+sum);
            }
            
            System.out.println("Suma es: "+sum);
            System.out.println("Promedio es: "+ (float) sum / arrayArgs.length );
        }
    }
}