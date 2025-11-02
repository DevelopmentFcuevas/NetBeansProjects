package vt41;

public class Vt41 {

    private void proceso1(){
        int a = 7, b = 0;
        int division = a /b;
        System.out.println(division);
    }
            
    public static void main(String[] args) {
        try{
            //proceso 1
            Vt41 curso = new Vt41();
            curso.proceso1();
        }catch(Exception ex){
            //manejo de la excepcion
            System.out.println(ex.getMessage());
        }finally{
            System.out.println("bloque finally");
        }
        
    }
    
}
