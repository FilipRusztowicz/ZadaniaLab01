package org.example.Lab01PDF;

import java.util.Scanner;


public class Zad8 {
    public static void main(String[] args) {
        Scanner sk = new Scanner(System.in);
        System.out.println("Podaj długość pierwszej przyprostokątnej");
        String aOdczyt = sk.next();
        double a = Double.parseDouble(aOdczyt);
        a*=a;
        System.out.println("Podaj długość drugiej przyprostokątnej");
        String bOdczyt = sk.next();
        double b = Double.parseDouble(bOdczyt);
        b*=b;
        double c = Math.sqrt(a+b);
        System.out.printf("Przeciwprostokątna wynosi: %1.3f\n",c);
    }
}
