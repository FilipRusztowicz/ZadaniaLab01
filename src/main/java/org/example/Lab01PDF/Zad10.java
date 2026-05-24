package org.example.Lab01PDF;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Zad10 {
    public static void main(String[] args) throws IOException {
        File file = new File("dane.txt");
        Scanner scanner = new Scanner(file);
        while(scanner.hasNext()){
            System.out.println(scanner.next());
        }
    }
}
