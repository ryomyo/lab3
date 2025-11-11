package org.oop.app;

public abstract class Hardware extends Produs{
    protected String numarModel;

    public String getNumarModel() {
        return numarModel;
    }

    public void setNumarModel(String numarModel) {
        this.numarModel = numarModel;
    }

    public Hardware(Integer idProdus, String denumire, Double pretUnitare, String numarModel) {
        super(idProdus, denumire, pretUnitare);
        this.numarModel = numarModel;
    }

    public Hardware() {
    }
}
