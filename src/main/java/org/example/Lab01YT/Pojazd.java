package org.example.Lab01YT;

public abstract class Pojazd {
    public String kolor;
    public String model;
    public Double cena;
    public Integer przebieg;

    public abstract void odpal();//metoda bez klamerek i z abstract(klasa też jest teraz abstract).
    // Kazda klasa dziedzicząca ma za zadanie uzupełnić ciało tej metody.

    public Pojazd(String kolor, String model, Double cena, Integer przebieg) {
        this.kolor = kolor;
        this.model = model;
        this.cena = cena;
        this.przebieg = przebieg;
    }

    public Pojazd(String model) {
        this.model = model;
    }

    public void wyswietlInformacje() {
        System.out.println("Model: " + model);
        System.out.println("Kolor: " + kolor);
        System.out.println("Cena: " + cena);
        System.out.println("Przebieg: " + przebieg);
    }
}
