package org.example.Lab01YT;

public class Pies implements Zwierze,Ssak{

    //zmienna bedzie dziedziczona przez wszystkie obiekty tego typu
    private static int licznikPsow = 0;
    //stała, niezmienialna wartość
    public static final int nogiPsa = 4;

    //przy stwoerzeniu nowego psa licznik idzie w góre
    public Pies(){
        licznikPsow++;
    }

    public static int getLicznikPsow(){
        return licznikPsow;
    }

    //blok kodu który wykonuje sie przy załądowaniu klasy
    static {
        licznikPsow=0;
    }

    @Override
    public void mow() {
        System.out.println("hał hał");
    }

    @Override
    public String getTyp() {
        return "Pies";
    }
    //przeciążenie funkjci z interfejsu
    public String getTyp(String tekst) {
        return "Pies" + tekst;
    }

    @Override
    public int getLiczbaNog() {
        return nogiPsa;
    }

    @Override
    public TypyRozmiarow getRozmiar() {
        return TypyRozmiarow.DUZY;
    }

    @Override
    public void spij() {
        System.out.println("pies spi");
    }

    @Override
    public void obudz() {
        System.out.println("pies wstal");;
    }
}
