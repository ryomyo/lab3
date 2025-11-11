package org.oop.app;

public class SistemBazeDeDate extends software{
    private String tipBazaDate;

    public String getTipBazaDate() {
        return tipBazaDate;
    }

    public void setTipBazaDate(String tipBazaDate) {
        this.tipBazaDate = tipBazaDate;
    }

    public SistemBazeDeDate(Integer idProdus, String denumire, Double pretUnitare, String versiune, String tipBazaDate) {
        super(idProdus, denumire, pretUnitare, versiune);
        this.tipBazaDate = tipBazaDate;
    }

    public SistemBazeDeDate() {
    }
}
