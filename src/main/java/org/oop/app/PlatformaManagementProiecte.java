package org.oop.app;

public class PlatformaManagementProiecte extends software{
    private Integer utilizatoriMaximi;

    public Integer getUtilizatoriMaximi() {
        return utilizatoriMaximi;
    }

    public void setUtilizatoriMaximi(Integer utilizatoriMaximi) {
        this.utilizatoriMaximi = utilizatoriMaximi;
    }

    public PlatformaManagementProiecte(Integer idProdus, String denumire, Double pretUnitare, String versiune, Integer utilizatoriMaximi) {
        super(idProdus, denumire, pretUnitare, versiune);
        this.utilizatoriMaximi = utilizatoriMaximi;
    }

    public PlatformaManagementProiecte() {
    }

}
