package org.example.Lab01YT;

import java.util.Scanner;

//pętle (while, do while)
public class Film12 {
    public static void main(String[] args) {
        System.out.println("podaj liczbe od 1-10");
        Scanner sc = new Scanner(System.in);
        int liczba = sc.nextInt();
        int iterator = 0;
        if(liczba>0 && liczba<10){
            while(iterator!=liczba){
                iterator++;
                System.out.println(iterator);
            }
        }
        iterator=0;
        if(liczba>0 && liczba<10){
            do {
                System.out.println("do");
                iterator++;
                System.out.println(iterator);
            }
            while(iterator!=liczba);
        }
    }


}
