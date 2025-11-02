package vt21;

public class Vt21 {

    private String nombre;
    private int edad;

    public void saludar(){
        nombre = "MitoCode";
        edad = 24;

        System.out.println("Hola "+nombre);
        System.out.println("Edad "+edad);
    }

    public static void main(String... argumentos) {
        Vt21 se = new Vt21();
        se.saludar();
    }

}
