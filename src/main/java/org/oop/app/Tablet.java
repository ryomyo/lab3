package org.oop.app;

public class Tablet extends SistemMobil {
    private Double diagonalaEcran;

    public Double getDiagonalaEcran() {
        return diagonalaEcran;
    }

    public void setDiagonalaEcran(Double diagonalaEcran) {
        this.diagonalaEcran = diagonalaEcran;
    }

    public Tablet(Integer idProdus, String denumire, Double pretUnitare, String numarModel, Double capacitateMemorie) {
        super(idProdus, denumire, pretUnitare, numarModel, capacitateMemorie);
        this.diagonalaEcran = diagonalaEcran;
    }

    public Tablet() {
    }
}
