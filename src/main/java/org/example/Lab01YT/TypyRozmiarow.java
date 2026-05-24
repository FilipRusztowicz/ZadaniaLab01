package org.example.Lab01YT;

public enum TypyRozmiarow {
    MALY("Mały", 1),
    SREDNI("Średni", 2),
    DUZY("Duży", 3);

    // Zmienne wewnątrz Enuma, do których te wartości wpadają
    private final String translation;
    private final int test;

    // Konstruktor Enuma
    TypyRozmiarow(String translation, int test) {
        this.translation = translation;
        this.test = test;
    }

    public String getTranslation() {
        return translation;
    }

    public int getTest() {
        return test;
    }
}
