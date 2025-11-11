package org.oop.app;

public class Notebook extends SistemMobil{
    private String tipPlacaVideo;

    public String getTipPlacaVideo() {
        return tipPlacaVideo;
    }

    public void setTipPlacaVideo(String tipPlacaVideo) {
        this.tipPlacaVideo = tipPlacaVideo;
    }

    public Notebook(Integer idProdus, String denumire, Double pretUnitare, String numarModel, Double capacitateMemorie, String tipPlacaVideo) {
        super(idProdus, denumire, pretUnitare, numarModel, capacitateMemorie);
        this.tipPlacaVideo = tipPlacaVideo;
    }

    public Notebook(int i, String asusVivoBook, double v, String x515EA, String integratăIntelIris) {
    }
}
