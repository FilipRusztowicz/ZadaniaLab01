package org.example.Lab01YT;

import java.util.Scanner;

public class Film16 {
    public static void main(String[] args) {
        // 1. Przekazywanie argumentów o zmiennej długości (varargs)
        getIndexAndShowValue(10, 11, 12, 13, 14, 15);
        sout("KONIEC");

        // 2. Wywołanie metody rekurencyjnej
        //recursive(10);
    }

    // Metoda pobierająca indeks i wyświetlająca wartość
    private static void getIndexAndShowValue(int... numbers) {
        sout("Podaj numer indeksu: ");
        Scanner scanner = new Scanner(System.in);
        try {
            int index = getIndexFromUser(scanner);
            sout("Podałeś indeks numer: " + index + " dla którego wartość z tablicy to: " + numbers[index]);
        } catch (Exception e) {
            sout("Wystąpił błąd! " + e.getMessage());
            getIndexAndShowValue(numbers);
        }
    }

    // przykład metody rekurencyjnej
    private static void recursive(int x) {
        if (x == 0) {
            sout("JEST ZERO!");
        } else {
            sout(String.valueOf(x));
            recursive(x - 1);
        }
    }

    // Metoda zwracająca wartość
    private static int getIndexFromUser(Scanner scanner) {
        return scanner.nextInt();
    }


    private static void sout(String text) {
        System.out.println(text);
    }

    // Przeciążanie metod
    private static void sout(String text, String text2) {
        System.out.println(text + text2);
    }
}
