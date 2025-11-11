package org.oop.app;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        List<Produs> catalogProduse = new ArrayList<>();
        SistemOperare p1 = new SistemOperare( 1, "MS Windows", 450.0, "v10", "x86.64");
        catalogProduse.add(p1);
        SistemOperare p2 = new SistemOperare(2, "Apple MacOS", 1250.0, "v10.14", "MackBook Pro");
        catalogProduse.add(p2);
        SuitaOffice p3 = new SuitaOffice(3, "MS Office", 850.0, "v2010", "MS Windows 10");
        catalogProduse.add(p3);
        SistemDesktop p4 = new SistemDesktop(4, "PC Dell", 2700.0, "OptiPlex", "mini tower");
        catalogProduse.add(p4);
        SistemMobil p5 = new SistemMobil(5, "NB Lenovo", 4100.0, "IdeaPad", 16d);
        catalogProduse.add(p5);
        SistemMobil p6 = new SistemMobil(6, "iPhone", 6500.0, "11X", 6d);
        catalogProduse.add(p6);
        SistemeEnterprise p7 = new SistemeEnterprise(7, "SAP S/4HANA", 50000.0, "2024", "per user");
        catalogProduse.add(p7);
        ClientEmail p8 = new ClientEmail(8, "Mozilla Thunderbird", 0.0, "v115", "IMAP, POP3");
        catalogProduse.add(p8);
        PlatformaManagementProiecte p9 = new PlatformaManagementProiecte(9, "Jira Software", 1200.0, "v9.12", 500);
        catalogProduse.add(p9);
        MediuDeDezvoltare p10 = new MediuDeDezvoltare(10, "IntelliJ IDEA Ultimate", 600.0, "2024.1", "Java, Kotlin, Python");
        catalogProduse.add(p10);
        SistemBazeDeDate p11 = new SistemBazeDeDate(11, "Oracle Database EE", 15000.0, "19c", "relational");
        catalogProduse.add(p11);
        SistemServer p12 = new SistemServer(12, "HP ProLiant", 15000.0, "DL380 Gen11", 2);
        catalogProduse.add(p12);
        SmartPhone p13 = new SmartPhone(13, "Samsung Galaxy S24x", 4800.0, "SM-S928B", "Android 14");
        catalogProduse.add(p13);
        Tablet p14 = new Tablet(14, "Apple iPad Air", 3500.0, "A2588", 10.9);
        catalogProduse.add(p14);
        Notebook p15 = new Notebook(15, "ASUS VivoBook", 3800.0, "X515EA", "Integrată Intel Iris");
        catalogProduse.add(p15);
        Laptop p16 = new Laptop(16, "MacBook Pro M3", 10500.0, "A2991", 1.6);
        catalogProduse.add(p16);

        System.out.println("Catalogul conține " + catalogProduse.size() + " produse.");
    }
}