package org.example.modelo;

import java.util.Calendar;
import java.util.GregorianCalendar;

public class Fecha {
    int dia;
    int mes;
    int ano;

    Fecha (int dia, int mes, int ano){
        this.dia = dia;
        this.mes = mes;
        this.ano = ano;
    }
    Fecha(){
        Calendar c= GregorianCalendar.getInstance();
        dia=c.get(GregorianCalendar.DAY_OF_MONTH);
        mes=c.get(GregorianCalendar.MONTH)+1;
        ano=c.get(GregorianCalendar.YEAR);
    }
    void anadirDias(int dias){
        Calendar c= GregorianCalendar.getInstance();
        c.add(GregorianCalendar.DAY_OF_MONTH, dias);
        dia=c.get(GregorianCalendar.DAY_OF_MONTH);
        mes=c.get(GregorianCalendar.MONTH)+1;
        ano=c.get(GregorianCalendar.YEAR);
    }

    public String toString (){
        return dia + "/" + mes + "/" + ano;
    }
    int diferenciaEnDias(Fecha f) {
    	Calendar c1= new GregorianCalendar(ano, mes-1, dia);
    	Calendar c2= new GregorianCalendar(f.ano, f.mes-1, f.dia);

    	long difMiliSeg=c2.getTimeInMillis()-c1.getTimeInMillis();
    	System.out.println("DifMili:"+difMiliSeg);
    	return (int)(difMiliSeg/(24*60*60*1000));
    }
    public static void main (String arg[]){
      Fecha f = new Fecha();
      System.out.println(f);
      int difDias=f.diferenciaEnDias(new Fecha (22,2,2026));
      System.out.println("dif dias:"+difDias);

   Fecha fh= new Fecha();
   fh.anadirDias(30);
   System.out.println(fh);

    }


}
