package org.oop.app;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class Categorie {
    private Integer idCategorie;
    private String denumire;
    private Categorie categorieParinte;
    private List<Categorie> subCategoriii = new ArrayList<>();
    private List<Produs> produse = new ArrayList<>();

    public Integer getIdCategorie() {
        return idCategorie;
    }

    public void setIdCategorie(Integer idCategorie) {
        this.idCategorie = idCategorie;
    }

    public String getDenumire() {
        return denumire;
    }

    public void setDenumire(String denumire) {
        this.denumire = denumire;
    }

    public Categorie getCategorieParinte() {
        return categorieParinte;
    }

    public void setCategorieParinte(Categorie categorieParinte) {
        this.categorieParinte = categorieParinte;
    }

    public List<Categorie> getSubCategoriii() {
        return subCategoriii;
    }

    public void setSubCategoriii(List<Categorie> subCategoriii) {
        this.subCategoriii = subCategoriii;
    }

    public List<Produs> getProduse() {
        return produse;
    }

    public void setProduse(List<Produs> produse) {
        this.produse = produse;
    }

    public Categorie(Integer idCategorie, String denumire, Categorie categorieParinte) {
        this.idCategorie = idCategorie;
        this.denumire = denumire;
        this.categorieParinte = categorieParinte;
    }
    public void adaugaProdus(Produs produs){
        this.produse.add(produs);
    }
    public void adaugaSubCategorie(Categorie categorie){
        this.subCategoriii.add(categorie);
    }

    public List<Produs> getProduseCategorie(){
        List<Produs> produseCategorie = new ArrayList<>();
        produseCategorie.addAll(this.produse);
        for(Categorie categorie : this.subCategoriii){
            produseCategorie.addAll(categorie.getProduseCategorie());
        }
        return produseCategorie;
    }
    public List<Categorie> getSubCategoriiOf(Produs produs) {
        List<Categorie> categoriiProdus = new ArrayList<Categorie>();
        if (getProduseCategorie().contains(produs)) {
            categoriiProdus.add(this);
        }
        for (Categorie subCategorie : subCategoriii) {
            categoriiProdus.addAll(subCategorie.getSubCategoriiOf(produs));
        }
        return categoriiProdus;
    }


}

