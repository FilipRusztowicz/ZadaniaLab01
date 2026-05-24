package org.example.Lab01PDF;

import java.util.Scanner;

public class Zad9 {
    public static void main(String[] args) {
        String s="Jan Nowak 150 25,3";
        Scanner input=new Scanner(s);
        String s2 = input.next();//odczytuje po kolei, odziella spacją
        String s1 = input.next();
        double a=input.nextInt();
        double b=input.nextDouble();
        System.out.printf("%s %s %.2f\n",s2,s1,a*b);

    }
}
