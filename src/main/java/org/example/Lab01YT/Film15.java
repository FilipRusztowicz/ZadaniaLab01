package org.example.Lab01YT;

import java.util.InputMismatchException;
import java.util.Scanner;

//try cach finally wyjątki
public class Film15 {
    public static void main(String[] args) {
        int[] numbers = {10, 11, 12, 13, 14, 15};
        Scanner scanner = new Scanner(System.in);
        System.out.println("Podaj numer indeksu: ");
        try {
            int index = scanner.nextInt();
            System.out.println("Podałeś indeks numer " + index + ", którego wartość z tablicy to " + numbers[index]);
        } catch (InputMismatchException e) {
            System.out.println("Program nie przyjmuje innych wartości niż liczba całkowita!");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Podana wartość wykracza poza zakres tablicy!");
        } catch (Exception e) {
            System.out.println("Wystąpił błąd: " + e.getMessage());
        } finally {
            System.out.println("Koniec");
            scanner.close(); // Zamknięcie skanera
        }


    }
}
