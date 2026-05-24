package org.example.Lab01PDF;

public class Zad2 {
    public static void main(String[] args) {
        System.out.println("Zadania z programowania."); //zwykłe wypisanie
        System.out.println("Zadania z programowania.".charAt(0)); //napisy są traktowane jak tablica znaków indeksowana od 0, to polecenie wypisuje znak pierszy znak w zdaniu
        System.out.println("Zadania z programowania.".length()); //rozmiar zdania
        System.out.println("Zadania z programowania.".charAt(23)); // znak na 23 miejscu
        System.out.println("Zadania z programowania.".toUpperCase()); // wszystkie znaki sprowadza do małych liter
        System.out.println("Zadania z programowania.".toLowerCase()); // wszystkie znaki sprowadza do dużych liter
        System.out.println("Zadania z programowania.".indexOf('z')); // pokazuje ideks podanego znaku (rozróżnia małe i duże litery)
        System.out.println("Zadania z programowania.".indexOf("prog")); // pokazuje początek podanego łańcucha znaków
        System.out.println("Zadania z programowania.".replace('.','?')); //zamienia znaki
        System.out.println("Zadania z programowania.".replace("adania","dania")); // zamienia ciąg znaków
        System.out.println("Zadania z programowania.".replaceAll("ania","anka")); // zamienia wszystkie wysąpienia ciągu znaków
        System.out.println("Zadania z programowania.".replaceFirst("ania","anka")); // zamienia tylko pierwsze wystąpienie ciągu znaków
        System.out.println("Zadania z programowania.".substring(10)); // ucina wszystko przed indeksem 10
        System.out.println("Zadania z programowania.".substring(10,17)); // wycina fragment tekstu od indeksu 10 do 17
        System.out.println("Zadania z programowania.".concat("\b z podpowiedziami.")); //dodaje na końcu łańcucha podany ciąg znaków
        System.out.println("Zadania z programowania."+"\b"+" z odpowiedziami."); // skleja tekst
    }
}
