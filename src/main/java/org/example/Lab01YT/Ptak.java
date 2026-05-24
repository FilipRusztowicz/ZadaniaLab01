package org.example.Lab01YT;

//żeby zaaplikwoać interfejs, zamiast extends piszemy implements, a potem podpowiada ide co trzeba uzupełnić z interfejsu
public class Ptak implements Zwierze{
    @Override
    public void mow() {
        System.out.println("Gwizdu");
    }

    @Override
    public String getTyp() {
        return "Ptak";
    }

    @Override
    public int getLiczbaNog() {
        return 2;
    }

    @Override
    public TypyRozmiarow getRozmiar() {
        return TypyRozmiarow.MALY;
    }
}
