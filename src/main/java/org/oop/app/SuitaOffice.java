package org.oop.app;

public class SuitaOffice  extends software {
    private String tipSistemOperare;

    public String getTipSistemOperare() {
        return tipSistemOperare;
    }

    public void setTipSistemOperare(String tipSistemOperare) {
        this.tipSistemOperare = tipSistemOperare;
    }

    public SuitaOffice(Integer idProdus, String denumire, Double pretUnitare, String software, String tipSistemOperare) {
        super(idProdus, denumire, pretUnitare, software);
        this.tipSistemOperare = tipSistemOperare;
    }

    public SuitaOffice() {
    }
}
