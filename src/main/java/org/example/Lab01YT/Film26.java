package org.example.Lab01YT;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Scanner;
//odczyt i zapis do plików txt
public class Film26 {
    private static final String FILE_PATH = "src\\main\\resources\\test.txt";

    public static void main(String[] args) {

        //zapis
        Scanner scanner = new Scanner(System.in);
        System.out.println("Podaj tekst, który chcesz zapisać w pliku:");
        String text = scanner.nextLine();

        try {
            File file = new File(FILE_PATH);
            // FileWriter otwiera plik, PrintWriter pozwala na łatwe zapisywanie linii
            FileWriter fileWriter = new FileWriter(file);
            PrintWriter printWriter = new PrintWriter(fileWriter);

            printWriter.println("Użytkownik wpisał:");
            printWriter.println(text);

            //Musimy zamknąć PrintWriter, aby dane zostały fizycznie zapisane
            printWriter.close();
            System.out.println("Zapisano pomyślnie.");

        } catch (IOException e) {
            System.out.println("Wystąpił błąd podczas zapisu: " + e.getMessage());
        }

        //Odczyt
        try {
            Path path = Paths.get(FILE_PATH);

            // Files.readAllLines odczytuje cały plik i dzieli go na linie
            List<String> lines = Files.readAllLines(path);

            System.out.println("\nZawartość Twojego pliku:");
            for (String fileLine : lines) {
                System.out.println(fileLine);
            }

        } catch (IOException e) {
            System.out.println("Wystąpił błąd podczas odczytu: " + e.getMessage());
        }
    }
}
