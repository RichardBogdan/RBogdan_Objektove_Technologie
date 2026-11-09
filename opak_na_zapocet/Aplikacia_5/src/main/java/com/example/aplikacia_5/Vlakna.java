package com.example.aplikacia_5;

import javafx.application.Platform;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class Vlakna extends Thread{

    protected TextArea ta;
    protected String text;

    public Vlakna(TextArea ta, String text) {
        this.ta = ta;
        this.text = text;
    }

    @Override
    public void run() {
        for (int i = 0; i < text.length(); i++) {
            String znak = text.substring(i, i + 1);
            try {
                sleep(100);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
            Platform.runLater(() -> ta.appendText(znak + "\n"));
        }
    }
}
