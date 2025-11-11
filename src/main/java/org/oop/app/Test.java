package org.oop.app;

import java.util.ArrayList;
import java.util.List;

public class Test {
    public static void main(String[] args) {
        List<Produs> catalogProduse = new ArrayList<>();
        SistemOperare p1 = new SistemOperare(1, "MS Windows", 2450.0, "v7", "x86");
        SistemOperare p2 = new SistemOperare(2, "Apple MacOS", 1250.0, "v10.14", "MacBook Pro");
        SuitaOffice p3 = new SuitaOffice(3, "MS Office", 850.0, "v2010", "MS Windows 10");
        SistemDesktop p4 = new SistemDesktop(4, "PC Dell", 2700.0, "OptiPlex", "mini tower");
        SistemMobil p5 = new SistemMobil(5, "NB Lenovo", 4100.0, "IdeaPad", 16d);
        SistemMobil p6 = new SistemMobil(6, "iPhone", 6500.0, "11X", 6d);
        SistemeEnterprise p7 = new SistemeEnterprise(7, "SAP S/4HANA", 50000.0, "2024", "per user");
        ClientEmail p8 = new ClientEmail(8, "Mozilla Thunderbird", 0.0, "v115", "IMAP, POP3");
        PlatformaManagementProiecte p9 = new PlatformaManagementProiecte(9, "Jira Software", 1200.0, "v9.12", 500);
        MediuDeDezvoltare p10 = new MediuDeDezvoltare(10, "IntelliJ IDEA Ultimate", 600.0, "2024.1", "Java, Kotlin, Python");
        SistemBazeDeDate p11 = new SistemBazeDeDate(11, "Oracle Database EE", 15000.0, "19c", "relational");
        SistemServer p12 = new SistemServer(12, "HP ProLiant", 15000.0, "DL380 Gen11", 2);
        SmartPhone p13 = new SmartPhone(13, "Samsung Galaxy S24", 4800.0, "SM-S928B", "Android 14");
        Tablet p14 = new Tablet(14, "Apple iPad Air", 3500.0, "A2588", 10.9);
        Notebook p15 = new Notebook(15, "ASUS VivoBook", 3800.0, "X515EA", "Integrată Intel Iris");
        Laptop p16 = new Laptop(16, "MacBook Pro M3", 10500.0, "A2991", 1.6);
        catalogProduse.add(p1);
        catalogProduse.add(p2);
        catalogProduse.add(p3);
        catalogProduse.add(p4);
        catalogProduse.add(p5);
        catalogProduse.add(p6);
        catalogProduse.add(p7);
        catalogProduse.add(p8);
        catalogProduse.add(p9);
        catalogProduse.add(p10);
        catalogProduse.add(p11);
        catalogProduse.add(p12);
        catalogProduse.add(p13);
        catalogProduse.add(p14);
        catalogProduse.add(p15);
        catalogProduse.add(p16);
        System.out.println("------------------------------------");
        System.out.println("------ Test polimorfism: getClass ------");
        parcurgePolimorficPatternMatchingListaProduse(catalogProduse);


    }
    private static void parcurgePolimorficPatternMatchingListaProduse(List<Produs> catalogProduse){
        for (Produs p : catalogProduse) {
            System.out.println("--- Produs: " + p.getDenumire());

            if (p instanceof SistemOperare s) {
                System.out.println("  SistemOperare [instanceof]: " +
                        s.getVersiune() + " - Tip Hardware: " + s.getTipHardware());
            }

            if (p instanceof SuitaOffice s) {
                System.out.println("  SuitaOffice [instanceof]: " +
                        s.getVersiune() + " - Tip Sistem Operare: " + s.getTipSistemOperare());
            }

            if (p instanceof SistemeEnterprise s) {
                System.out.println("  SistemEnterprise [instanceof]: " +
                        s.getVersiune() + " - Licență: " + s.getLicentaTip());
            }
            if (p instanceof ClientEmail s) {
                System.out.println("  ClientEmail [instanceof]: " +
                        s.getVersiune() + " - Protocoale: " + s.getProtocoaleSuportate());
            }
            if (p instanceof PlatformaManagementProiecte s) {
                System.out.println("  PlatformaManagementProiecte [instanceof]: " +
                        s.getVersiune() + " - Utilizatori Maximi: " + s.getUtilizatoriMaximi());
            }
            if (p instanceof MediuDeDezvoltare s) {
                System.out.println("  MediuDeDezvoltare [instanceof]: " +
                        s.getVersiune() + " - Limbaje: " + s.getLimbajeSuportate());
            }
            if (p instanceof SistemBazeDeDate s) {
                System.out.println("  SistemBazeDeDate [instanceof]: " +
                        s.getVersiune() + " - Tip Bază Date: " + s.getTipBazaDate());
            }
            if (p instanceof SistemDesktop s) {
                System.out.println("  SistemDesktop [instanceof]: " +
                        s.getNumarModel() + " - Tip Arhitectură: " + s.getTipArhitectura());
            }

            if (p instanceof SistemServer s) {
                System.out.println("  SistemServer [instanceof]: " +
                        s.getNumarModel() + " - Nr Procesoare: " + s.getNumarProcesoare());
            }

            if (p instanceof SistemMobil s) {
                if (p.getClass().equals(SistemMobil.class)) {
                    System.out.println("  SistemMobil [instanceof]: " +
                            s.getNumarModel() + " - Capacitate Memorie: " + s.getCapacitateMemorie());
                }
            }

            if (p instanceof SmartPhone s) {
                System.out.println("  SmartPhone [instanceof]: " +
                        s.getNumarModel() + " - Sistem Operare: " + s.getSistemOperare());
            }
            if (p instanceof Tablet s) {
                System.out.println("  Tablet [instanceof]: " +
                        s.getNumarModel() + " - Diagonală Ecran: " + s.getDiagonalaEcran());
            }
            if (p instanceof Notebook s) {
                System.out.println("  Notebook [instanceof]: " +
                        s.getNumarModel() + " - Tip Placă Video: " + s.getTipPlacaVideo());
            }
            if (p instanceof Laptop s) {
                System.out.println("  Laptop [instanceof]: " +
                        s.getNumarModel() + " - Greutate: " + s.getGreutate() + " kg");
            }
        }
    }
}
