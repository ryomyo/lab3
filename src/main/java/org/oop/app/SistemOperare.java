package org.oop.app;

public class SistemOperare extends software{
    private String tipHardware;

    public String getTipHardware() {
        return tipHardware;
    }

    public void setTipHardware(String tipHardware) {
        this.tipHardware = tipHardware;
    }

    public SistemOperare(Integer idProdus, String denumire, Double pretUnitare, String software, String tipHardware) {
        super(idProdus, denumire, pretUnitare, software);
        this.tipHardware = tipHardware;
    }

    public SistemOperare() {
    }
}
