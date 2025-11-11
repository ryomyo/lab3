package org.oop.app;

public class MediuDeDezvoltare extends software{
    private String limbajeSuportate;

    public String getLimbajeSuportate() {
        return limbajeSuportate;
    }

    public void setLimbajeSuportate(String limbajeSuportate) {
        this.limbajeSuportate = limbajeSuportate;
    }

    public MediuDeDezvoltare(Integer idProdus, String denumire, Double pretUnitare, String versiune, String limbajeSuportate) {
        super(idProdus, denumire, pretUnitare, versiune);
        this.limbajeSuportate = limbajeSuportate;
    }

    public MediuDeDezvoltare() {
    }
}
