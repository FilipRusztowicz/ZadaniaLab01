package org.example.Lab01PDF;

import static java.lang.Math.E;

public class Zad6 {
    public static void main(String[] args) {
        System.out.printf("Liczba e = %1.10f\n",E); // jakby tak zrobić %15.10f to wtedy: 15 liczb przed przecinkiem, 10 po przecinku
        System.out.printf("Liczba pi = %1.10f\n",Math.PI);
        System.out.printf("Liczba fi = %1.10f\n",(1+Math.sqrt(5))/2);
    }
}
