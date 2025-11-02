package vt32;

import java.util.Calendar;
import java.util.GregorianCalendar;

public class Gregoriano {

    public static void main(String[] args) {
        
        Calendar calendario = new GregorianCalendar();
        Calendar cal = Calendar.getInstance();

        int anio = calendario.get(Calendar.YEAR);

        System.out.println("anio: "+anio);

    }
}
