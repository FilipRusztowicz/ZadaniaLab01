package org.example.Lab01YT;
//można korzystać z wielu interfejsów, po przecinku sie je dodaje
//Można dziedziczyć i używać interfejsów jednocześnie, najpierw extends potem implements
public class  Kot extends Czworonogi implements Zwierze,Ssak{
    @Override
    public void mow() {
        System.out.println("miał");
    }

    @Override
    public String getTyp() {
        return "Kot";
    }

    @Override
    public int getLiczbaNog() {
        return 4;
    }

    @Override
    public TypyRozmiarow getRozmiar() {
        return TypyRozmiarow.SREDNI;
    }

    @Override
    public void spij() {
        System.out.println("kot spi");
    }

    @Override
    public void obudz() {
        Zwierze.super.obudz();
        Ssak.super.obudz();
    }
}
