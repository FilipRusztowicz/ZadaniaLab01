package org.example.Lab01YT;

import java.util.Scanner;
//scanner
public class Film8 {
    public static void main(String[] args) {
        System.out.println("WZORY MATEMATYCZNE:");
        Scanner sc = new Scanner(System.in);
//    System.out.print("Podaj długość boku kwadratu aby wyliczyć jego obwód: ");
//    int sideLength = sc.nextInt();
//    System.out.println("Obwód kwadratu to: " + (4 * sideLength));
//    System.out.print("Podaj długość boku A prostokąta: ");
//    int sideLengthA = sc.nextInt();
//    System.out.print("Podaj długość boku B prostokąta: ");
//    int sideLengthB = sc.nextInt();
//    System.out.println("Obwód prostokąta: " + (2 * sideLengthA + 2 * sideLengthB));
        System.out.print("Podaj długość boku A prostokąta: ");
        double sideLengthA = sc.nextDouble();
        System.out.print("Podaj długość boku B prostokąta: ");
        int sideLengthB = sc.nextInt();
        System.out.println("Pole prostokąta: " + (sideLengthA * sideLengthB));
    }
}
