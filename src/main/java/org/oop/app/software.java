package org.oop.app;

public abstract class software extends Produs {
    protected String versiune;


    public String getVersiune() {
        return versiune;
    }

    public void setVersiune(String versiune) {
        this.versiune = versiune;
    }

    public software(Integer idProdus, String denumire, Double pretUnitare, String versiune) {
        super(idProdus, denumire, pretUnitare);
        this.versiune = versiune;
    }

    public software() {
    }
}
