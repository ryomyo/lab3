package org.oop.app;

public class SistemMobil extends Hardware {
    protected Double capacitateMemorie;

    public Double getCapacitateMemorie() {
        return capacitateMemorie;
    }

    public void setCapacitateMemorie(Double capacitateMemorie) {
        this.capacitateMemorie = capacitateMemorie;
    }

    public SistemMobil(Integer idProdus, String denumire, Double pretUnitare, String numarModel, Double capacitateMemorie) {
        super(idProdus, denumire, pretUnitare, numarModel);
        this.capacitateMemorie = capacitateMemorie;
    }

    public SistemMobil() {
    }
}
