package org.example.Lab01YT;

public class Rower extends Pojazd {
    public Rower(String model) {
        super(model);
    }

    public void zadzwonDzwonkiem() {
        System.out.println("Dryń! Dryń!");
    }

    @Override
    public void odpal() {
        System.out.println("a to rower, rower nie robi brum");
    }
}
