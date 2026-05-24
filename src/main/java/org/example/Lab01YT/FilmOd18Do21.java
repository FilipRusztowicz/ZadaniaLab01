package org.example.Lab01YT;
//trworzenie klas, wykoszysytwanie ich, dziedziczenie, polimofizm, gettery, settery
//extends -> dziedziczenie
//super -> odwołanie no klasy nadrzędnej (rodzica)
//@Override -> nadpisuje istniejącą metode do której ma klasa dostep
//
public class FilmOd18Do21 {
    public static void main(String[] args) {
//        Auto auto = new Auto();
//        auto.cena= 7500.0;
//        auto.kolor="srebrny";
//        auto.model = "passat b5";
//        auto.przebieg = 300000;

        Auto auto = new Auto("passat b5");
        auto.cena= 7570.0;
        auto.kolor="srebrny";
        auto.przebieg = 300900;
        System.out.println("\nDrugie auto:");
        System.out.println("Model: " + auto.model);
        System.out.println("Kolor: " +auto.kolor);
        System.out.println("Cena: " + auto.cena);
        System.out.println("Przebieg: " + auto.przebieg);

        Auto auto2 = new Auto("Fiat 126p");
        auto2.cena= 7500.0;
        auto2.kolor="czerwony";
        auto2.przebieg = 300000;
        System.out.println("\nDrugie auto:");
        auto2.wyswietlInformacje();

        Rower rower = new Rower("Składak");
        rower.kolor = "czarny";
        rower.cena = 1000.0;

        rower.wyswietlInformacje();
        rower.zadzwonDzwonkiem();

        Auto auto3 = new Auto("Corsa");
        auto3.setPredkoscMaksymalna(90);
        Integer predkoscMaxAuto3=auto3.getPredkoscMaksymalna();
        System.out.println("Zmieniona predkosc maksymalna"+predkoscMaxAuto3);

        Ciezarowka man = new Ciezarowka("Man");
        auto3.odpal();
        rower.odpal();
        man.odpal();
    }
}
