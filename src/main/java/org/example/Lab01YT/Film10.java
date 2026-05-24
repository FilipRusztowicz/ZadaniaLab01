package org.example.Lab01YT;

import java.util.Scanner;
//switch case
public class Film10 {
    public static void main(String[] args) {
        String newline = System.lineSeparator();
        System.out.println("WZORY MATEMATYCZNE:");
        System.out.println("Wybierz wzór:" + newline + "1 lub 6) Obwód kwadratu" + newline + "2) Obwód prostokąta");
        Scanner sc = new Scanner(System.in);
        int option = sc.nextInt();

       String choosenOption= switch (option) {
            case 1,6 -> {
                System.out.print("Podaj długość boku kwadratu aby wyliczyć jego obwód: ");
                int sideLength = sc.nextInt();
                System.out.println("Obwód kwadratu to: " + (4 * sideLength));
                yield "wybrales opcje " + option;
            }
            case 2-> {
                System.out.print("Podaj długość boku A prostokąta: ");
                int sideLengthA = sc.nextInt();
                System.out.print("Podaj długość boku B prostokąta: ");
                int sideLengthB = sc.nextInt();
                System.out.println("Obwód prostokąta: " + (2 * sideLengthA + 2 * sideLengthB));
                yield "wybrales opcje " + option;

            }
            case 3-> {
                System.out.print("Podaj długość boku A prostokąta: ");
                double sideLengthAA = sc.nextDouble();
                System.out.print("Podaj długość boku B prostokąta: ");
                int sideLengthBB = sc.nextInt();
                System.out.println("Pole prostokąta: " + (sideLengthAA * sideLengthBB));
                yield "wybrales opcje " + option;

            }
            default -> {
                System.out.println("Brak takiej opcji!!!");
                yield "brak ";
            }
        };
        System.out.println(choosenOption);

/*
        switch (option) {
            case 1: {
                System.out.print("Podaj długość boku kwadratu aby wyliczyć jego obwód: ");
                int sideLength = sc.nextInt();
                System.out.println("Obwód kwadratu to: " + (4 * sideLength));
            }
            case 2: {
                System.out.print("Podaj długość boku A prostokąta: ");
                int sideLengthA = sc.nextInt();
                System.out.print("Podaj długość boku B prostokąta: ");
                int sideLengthB = sc.nextInt();
                System.out.println("Obwód prostokąta: " + (2 * sideLengthA + 2 * sideLengthB));
            }
            case 3: {
                System.out.print("Podaj długość boku A prostokąta: ");
                double sideLengthAA = sc.nextDouble();
                System.out.print("Podaj długość boku B prostokąta: ");
                int sideLengthBB = sc.nextInt();
                System.out.println("Pole prostokąta: " + (sideLengthAA * sideLengthBB));
            }
            default:
                System.out.println("Brak takiej opcji!!!");
        }

 */

    }
}
