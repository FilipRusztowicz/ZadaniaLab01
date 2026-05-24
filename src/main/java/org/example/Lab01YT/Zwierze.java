package org.example.Lab01YT;
//interfejs domyślnie jest abstract
public interface Zwierze {
    //Można tworzyć zmienne w interfejsach, ale zawsze będą one public static final
    //public static final String test = "abc";
    void mow();
    String getTyp();
    int getLiczbaNog();
    TypyRozmiarow getRozmiar();

    default void spij(){
        System.out.println("ZZZZ");
    }

    default void obudz(){
        System.out.println("wstalem");
    }
}
