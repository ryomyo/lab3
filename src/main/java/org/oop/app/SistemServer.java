package org.oop.app;

public class SistemServer extends Hardware {
    private Integer numarProcesoare;

    public Integer getNumarProcesoare() {
        return numarProcesoare;
    }

    public void setNumarProcesoare(Integer numarProcesoare) {
        this.numarProcesoare = numarProcesoare;
    }

    public SistemServer(Integer idProdus, String denumire, Double pretUnitare, String numarModel, Integer numarProcesoare) {
        super(idProdus, denumire, pretUnitare, numarModel);
        this.numarProcesoare = numarProcesoare;
    }

    public SistemServer() {
    }
}
