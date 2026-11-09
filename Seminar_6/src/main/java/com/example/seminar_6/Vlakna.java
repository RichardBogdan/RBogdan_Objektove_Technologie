package com.example.seminar_6;

import javafx.application.Platform;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TextArea;

public class Vlakna extends Thread {
    private String typ;
    private int n;
    private TextArea ta;
    private ProgressBar pb;

    public Vlakna(String typ, int n, TextArea ta, ProgressBar pb) {
        this.typ = typ;
        this.n = n;
        this.ta = ta;
        this.pb = pb;
    }

    @Override
    public void run() {
        long fakt = 1, a = 0, b = 1;
        for (int i = 1; i <= n; i++) {
            long hodnota;
            switch (typ) {
                case "faktorial": fakt *= i; hodnota = fakt; break;
                case "mocnina": hodnota = (long) i * i; break;
                default: long dalsie = a + b; a = b; b = dalsie; hodnota = a; break;
            }

            String riadok = typ + "(" + i + ") = " + hodnota;
            double podiel = i / (double) n;

            Platform.runLater(() -> {
                ta.appendText(riadok + "\n");
                pb.setProgress(podiel);
            });

            try {
                sleep(100);
            } catch (InterruptedException e) {
                return;
            }
        }
    }
}
