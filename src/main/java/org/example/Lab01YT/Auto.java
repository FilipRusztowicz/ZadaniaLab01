package org.example.Lab01YT;

public class Auto extends Pojazd {
    public Integer km;
    private Integer predkoscMaksymalna = 120;

    @Override
    public void odpal() {
        System.out.println("brum brum brum");
    }

    public Auto(String model) {
        super(model);
    }
    //geter -> ładnie zwraca pole klasy
    public Integer getPredkoscMaksymalna() {
        return predkoscMaksymalna;
    }
    //setter -> ładnie ustawia pole klasy
    public void setPredkoscMaksymalna(Integer predkoscMaksymalna) {
        this.predkoscMaksymalna = predkoscMaksymalna;
    }

    @Override
    public void wyswietlInformacje() {
        super.wyswietlInformacje();
        System.out.println("KM: " + String.format("%d", km));
    }
}
