package com.example.aplikacia_4;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.layout.Pane;

public class HelloController {

    @FXML protected Pane root;
    @FXML protected TextArea ta1, ta2;
    private Vlakna v;

    @FXML
    private void initialize() {
        v = new Vlakna(ta1, ta2);
        v.setDaemon(true);    // po zatvorení okna vlákno nezostane bežať na pozadí
        v.start();
    }

    // tlačidlo: zastaví vypisovanie
    @FXML
    private void vypzap() {
        v.zastav();
    }
}