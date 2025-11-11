package org.oop.app;

public class SistemeEnterprise extends software {
    private String licentaTip;

    public String getLicentaTip() {
        return licentaTip;
    }

    public void setLicentaTip(String licentaTip) {
        this.licentaTip = licentaTip;
    }

    public SistemeEnterprise(Integer idProdus, String denumire, Double pretUnitare, String versiune, String licentaTip) {
        super(idProdus, denumire, pretUnitare, versiune);
        this.licentaTip = licentaTip;
    }

    public SistemeEnterprise() {
    }
}
