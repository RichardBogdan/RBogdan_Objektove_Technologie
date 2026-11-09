package com.example.seminar_6du;

import javafx.application.Platform;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;

public class Zamestnanec extends Thread {
    private int id;
    private BankovyUcet ucet;
    private String operacia;
    private int suma;
    private TextArea ta;
    private Label balance;

    public Zamestnanec(int id, BankovyUcet ucet, String operacia, int suma, TextArea ta, Label balance) {
        this.id = id;
        this.ucet = ucet;
        this.operacia = operacia;
        this.suma = suma;
        this.ta = ta;
        this.balance = balance;
    }

    @Override
    public void run() {
        try {
            sleep((long) (Math.random() * 500));
        } catch (InterruptedException e) {
            return;
        }

        int novy;
        String typ;
        if (operacia.equals("Vklad")) {
            novy = ucet.vloz(suma);
            typ = "vklad";
        } else {
            novy = ucet.vyber(suma);
            typ = "výber";
        }

        String riadok;
        if (novy < 0) {
            riadok = "Zamestnanec " + id + ": výber " + suma + " € zamietnutý, nedostatok peňazí";
        } else {
            riadok = "Zamestnanec " + id + ": " + typ + " " + suma + " €, zostatok " + novy + " €";
        }

        Platform.runLater(() -> {
            ta.appendText(riadok + "\n");
            balance.setText(ucet.getStav() + " €");
        });
    }
}