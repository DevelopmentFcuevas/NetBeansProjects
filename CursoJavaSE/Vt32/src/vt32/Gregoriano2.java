package vt32;

import java.util.Calendar;
import java.util.GregorianCalendar;

public class Gregoriano2 {

    public static void main(String[] args) {
        
        Calendar calendario = new GregorianCalendar(2015, Calendar.DECEMBER, 25);
        int MES = calendario.get(Calendar.MONTH);

        System.out.println("mes: "+MES);

    }
}
