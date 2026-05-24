package org.example.Lab01PDF;

import java.util.Scanner;

public class Zad7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Podaj temperature w stopniach celcjusza : ");
        String C=input.next();

        if(C.contains(",")){
           C=C.replace(",",".");
        }

        System.out.println("Twoja temperatura w stopniach celcjusza: "+C);
        double celcjusz = Double.parseDouble(C);
        double farenheit = celcjusz*1.8+32;
        System.out.printf("Twoja temperatura w stopniach farenheita: %1.1f\n",farenheit);

    }

}
