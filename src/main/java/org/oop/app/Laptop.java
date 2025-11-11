package org.oop.app;

public class Laptop extends SistemMobil{
    private Double greutate;

    public Double getGreutate() {
        return greutate;
    }

    public void setGreutate(Double greutate) {
        this.greutate = greutate;
    }

    public Laptop(Integer idProdus, String denumire, Double pretUnitare, String numarModel, Double capacitateMemorie) {
        super(idProdus, denumire, pretUnitare, numarModel, capacitateMemorie);
        this.greutate = greutate;
    }

    public Laptop() {
    }
}
