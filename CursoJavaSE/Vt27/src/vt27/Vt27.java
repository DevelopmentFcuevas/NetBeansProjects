package vt27;

public class Vt27 {

    public static void main(String[] args) {
        Celular celular1 = new Celular();
        
        celular1.setNombre("LG");
        celular1.setColor("NEGRO");
        //celular1.setSerie("123456");

        String nombre = celular1.getNombre();
        //System.out.println(nombre);
        celular1.mostrar();
    }

}
