package org.example.Lab01PDF;

import java.util.Scanner;

public class Zad11 {
    public static final String[] dniTygodnia={"niedziela","poniedzialek","wtorek","środa","czwartek","piątek","sobota"};
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("podaj date, format dd.mm.rrrr: ");
        String data = sc.next();
        int dzien = Integer.parseInt(data.substring(0,2));
        int  miesiac= Integer.parseInt(data.substring(3,5));
        int rok = Integer.parseInt(data.substring(6,10));
        int pomocniczaZ=0;
        int pomocniczaC=0;

        if(miesiac>2){
            pomocniczaZ=rok;
            pomocniczaC=2;
        }else{
            pomocniczaZ=rok-1;
        }

        int dzienTygodnia=(23*miesiac/9+dzien+4+rok+pomocniczaZ/4-pomocniczaZ/100+pomocniczaZ/400-pomocniczaC)%7;
        System.out.println("dzien tygodnia to: " + dniTygodnia[dzienTygodnia]);

    }

}
