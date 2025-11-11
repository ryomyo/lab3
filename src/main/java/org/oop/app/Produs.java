package org.oop.app;

import java.util.Objects;

public class Produs {
    private Integer idProdus;
    private String denumire;
    private Double pretUnitare;

    public Produs() {
    }

    public Integer getIdProdus() {
        return idProdus;
    }

    public void setIdProdus(Integer idProdus) {
        this.idProdus = idProdus;
    }

    public String getDenumire() {
        return denumire;
    }

    public void setDenumire(String denumire) {
        this.denumire = denumire;
    }

    public Double getPretUnitare() {
        return pretUnitare;
    }

    public void setPretUnitare(Double pretUnitare) {
        this.pretUnitare = pretUnitare;
    }

    public Produs(Integer idProdus, String denumire, Double pretUnitare) {
        this.idProdus = idProdus;
        this.denumire = denumire;
        this.pretUnitare = pretUnitare;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Produs produs = (Produs) o;
        return Objects.equals(idProdus, produs.idProdus);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(idProdus);
    }
}
