package org.oop.app;

public class SistemDesktop extends Hardware {
    public String tipArhitectura;

    public String getTipArhitectura() {
        return tipArhitectura;
    }

    public void setTipArhitectura(String tipArhitectura) {
        this.tipArhitectura = tipArhitectura;
    }

    public SistemDesktop(Integer idProdus, String denumire, Double pretUnitare, String numarModel, String tipArhitectura) {
        super(idProdus, denumire, pretUnitare, numarModel);
        this.tipArhitectura = tipArhitectura;
    }

    public SistemDesktop() {
    }
}
