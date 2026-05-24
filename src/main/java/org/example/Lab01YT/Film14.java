package org.example.Lab01YT;

import java.util.Scanner;

//tablice dwuwymiaroe i macierze
public class Film14 {
    public static void main(String[] args) {

        int[] numbers = {10, 11, 12, 13, 14, 15};

        int[][] numbersMatrix = {
                {10, 11, 12},
                {13, 14},
                {15, 16, 17},
                {18}
        };

        //--- PRZYKŁAD 1: Użycie 'continue' i 'break' w pętli jednowymiarowej ---

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == 10 || numbers[i] == 11) {
                continue; // Pomija iterację, jeśli wartość to 10 lub 11
            }
            if (numbers[i] == 13) {
                break; // Przerywa pętlę na wartości 13
            }
            System.out.println(numbers[i]);
        }


        // --- PRZYKŁAD 2: Rozbijanie Stringa na tablicę znaków i pętla for-each ---
        System.out.println("Podaj dowolne słowo: ");
        Scanner scanner = new Scanner(System.in);
        String word = scanner.next();

        // Pętla for-each: przechodzimy po znakach słowa (przekształconego na tablicę char)
        for (char wordPart : word.toCharArray()) {
            System.out.print(wordPart + " ");
        }
        System.out.println(); // Znak nowej linii po wyświetleniu słowa ze spacjami


        // --- PRZYKŁAD 3: Iterowanie po macierzy dwuwymiarowej i sumowanie ---
        int sumGlobal = 0;

        for (int i = 0; i < numbersMatrix.length; i++) {
            int sum = 0;

            for (int j = 0; j < numbersMatrix[i].length; j++) {
                if (numbersMatrix[i][j] == 13) {
                    continue; // Pomiń wypisywanie i sumowanie wartości 13
                }

                System.out.print(numbersMatrix[i][j] + " ");
                sum += numbersMatrix[i][j];
            }
            System.out.println();
            sumGlobal += sum;
        }
        System.out.println("Suma globalna macierzy (z pominięciem 13): " + sumGlobal);


        // --- PRZYKŁAD 4: ZADANIE - Choinka z gwiazdek (pętle zagnieżdżone) ---
        System.out.println("\nPodaj ilość poziomów choinki: ");
        int levelsCount = scanner.nextInt();

        for (int i = 0; i < levelsCount; i++) {
            for (int j = 0; j < levelsCount - i - 1; j++) {
                System.out.print(" ");
            }
            for (int k = 0; k < (2 * i + 1); k++) {
                System.out.print("*");
            }
            System.out.println();
        }

    }
}
