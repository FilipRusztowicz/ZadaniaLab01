package org.example.Lab01YT;
//interfejsy, polimorfizm, enum, statyczne zmienne i metody
public class FilmOd22Do25 {
    public static void main(String[] args) {
        Ptak ptak = new Ptak();
        Kot kot = new Kot();
        Pies pies = new Pies();
        
        System.out.println("--- Ptak ---");
        ptak.mow();
        System.out.println("Liczba nog: " + ptak.getLiczbaNog());
        ptak.spij();
        ptak.obudz();

        System.out.println("--- Kot ---");
        kot.mow();
        System.out.println("Liczba nog: " + kot.getLiczbaNog());
        kot.spij();
        kot.obudz();

        //polimorfizm statyczny -> przeciążanie metod
        System.out.println(pies.getTyp());
        System.out.println(pies.getTyp("Doberman"));

        //polimofrizm dynamiczny -> klasy są tak napisane że można dynamicznie pracować na obiektach o wspólnym interfejsie
        Zwierze[] zwierzeta = {ptak,kot,pies};

        for(Zwierze zwierze : zwierzeta){
            pokarzInfo(zwierze);
            System.out.println("==============");
        }

        System.out.println(kot.getRozmiar().getTranslation());
        if (TypyRozmiarow.DUZY.equals(kot.getRozmiar())) {
            System.out.println("Kot jest duży!");
        } else {
            System.out.println("Kot nie jest duży.");
        }

        System.out.println("--------------------");

        // Pętla po wszystkich wartościach Enuma
        // Metoda .values() zwraca tablicę ze wszystkimi opcjami, jakie dodaliśmy do SizeType
        System.out.println("Dostępne rozmiary:");
        for (TypyRozmiarow size : TypyRozmiarow.values()) {
            System.out.println("- " + size + " (Tłumaczenie: " + size.getTranslation() + ")");
        }

        Pies pies1 = new Pies();
        Pies pies2 = new Pies();
        System.out.println("liczba psow:"+ Pies.getLicznikPsow());
        System.out.println("liczba nóg psa" + Pies.nogiPsa);

    }

    private static void pokarzInfo(Zwierze z){
        System.out.println(z.getTyp());
        z.mow();
        z.spij();
        z.obudz();
    }

}
