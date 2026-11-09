package com.example.aplikacia_4;

import javafx.application.Platform;
import javafx.scene.control.TextArea;

public class Vlakna extends Thread {
    private TextArea ta1, ta2;      // ta1 = párne čísla, ta2 = nepárne čísla
    private boolean bezat = true;   // pomocná premenná zo slajdu 18

    public Vlakna(TextArea ta1, TextArea ta2) {
        this.ta1 = ta1;
        this.ta2 = ta2;
    }

    // volá ju controller po stlačení tlačidla
    public void zastav() {
        bezat = false;
    }

    @Override
    public void run() {
        int i = 0;
        while (bezat) {                       // "do nekonečna", kým niekto nenastaví bezat na false
            String riadok = i + "\n";         // hotový text pre lístok
            if (i % 2 == 0) {
                Platform.runLater(() -> ta1.appendText(riadok));   // okno mení len FX vlákno
            } else {
                Platform.runLater(() -> ta2.appendText(riadok));
            }
            i++;
            try {
                sleep(100);
            } catch (InterruptedException e) {
                return;
            }
        }
    }
}