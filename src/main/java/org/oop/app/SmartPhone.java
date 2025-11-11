package org.oop.app;

public class SmartPhone extends SistemMobil {

    private String sistemOperare;

    public String getSistemOperare() {
        return sistemOperare;
    }

    public void setSistemOperare(String sistemOperare) {
        this.sistemOperare = sistemOperare;
    }

    public SmartPhone(Integer idProdus, String denumire, Double pretUnitare, String numarModel, Double capacitateMemorie, String sistemOperare) {
        super(idProdus, denumire, pretUnitare, numarModel, capacitateMemorie);
        this.sistemOperare = sistemOperare;
    }

    public SmartPhone(int i, String samsungGalaxyS24, double v, String s, String string) {
    }
}
