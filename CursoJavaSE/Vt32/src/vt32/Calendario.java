package vt32;

import java.util.Calendar;

public class Calendario {

    public static void main(String[] args) {
        
        Calendar calendario = Calendar.getInstance();
        int anio = calendario.get(Calendar.YEAR);
        //int day = fecha.getDay();

        System.out.println("anio: "+anio/*+" day: "+day*/);

    }

}
