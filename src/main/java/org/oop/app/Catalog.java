package org.oop.app;

import java.util.ArrayList;
import java.util.List;

public class Catalog {
    private Integer idCatalog;
    private String denumire;
    private List<Categorie> categoriiProduse =new ArrayList<>();

    public Integer getIdCatalog() {
        return idCatalog;
    }

    public void setIdCatalog(Integer idCatalog) {
        this.idCatalog = idCatalog;
    }

    public String getDenumire() {
        return denumire;
    }

    public void setDenumire(String denumire) {
        this.denumire = denumire;
    }

    public List<Categorie> getCategoriiProduse() {
        return categoriiProduse;
    }

    public void setCategoriiProduse(List<Categorie> categoriiProduse) {
        this.categoriiProduse = categoriiProduse;
    }

    public Catalog(Integer idCatalog, String denumire) {
        this.idCatalog = idCatalog;
        this.denumire = denumire;
    }

    public void adaugaCategorie(Categorie categorie){
        this.categoriiProduse.add(categorie);
    }
    public List<Categorie> getCategoriiProdus(Produs produs){
        List<Categorie> categoriiProdus = new ArrayList<>();
        for (Categorie categorie : categoriiProduse) {
            categoriiProdus.addAll(categorie.getSubCategoriiOf(produs));
        }
        return categoriiProdus;
    }


}

