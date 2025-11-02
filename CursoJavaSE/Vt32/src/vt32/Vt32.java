package vt32;

import java.util.Date;

public class Vt32 {

    public static void main(String[] args) {
        
        Date fecha = new Date();
        int anio = fecha.getYear()+1900;
        int day = fecha.getDay();

        System.out.println("anio: "+anio+" day: "+day);

    }

}
