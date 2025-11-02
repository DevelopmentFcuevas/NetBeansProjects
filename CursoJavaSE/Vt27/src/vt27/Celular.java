package vt27;

public class Celular {
    private String nombre;
    private String color;
    private String serie;

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public String getNombre(){
        return nombre;
    }


    public void setColor(String color){
        this.color = color;
    }

    public String getColor(){
        return color;
    }

    public void setSerie(String serie){
        this.serie = serie;
    }

    public String getSerie(){
        //aqui podemos hacer una validacion previa
        if(serie == null){
            serie = "SIN SERIE";
        }
        return serie;
    }

    public void mostrar(){
        //System.out.println(nombre+"-"+color+"-"+serie);
        System.out.println(getNombre()+"-"+getColor()+"-"+getSerie());
    }

}
