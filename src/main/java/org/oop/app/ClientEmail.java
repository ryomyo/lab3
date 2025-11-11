package org.oop.app;

public class ClientEmail extends software{
    private String protocoaleSuportate;

    public String getProtocoaleSuportate() {
        return protocoaleSuportate;
    }

    public void setProtocoaleSuportate(String protocoaleSuportate) {
        this.protocoaleSuportate = protocoaleSuportate;
    }

    public ClientEmail(Integer idProdus, String denumire, Double pretUnitare, String versiune, String protocoaleSuportate) {
        super(idProdus, denumire, pretUnitare, versiune);
        this.protocoaleSuportate = protocoaleSuportate;
    }

    public ClientEmail() {
    }
}
