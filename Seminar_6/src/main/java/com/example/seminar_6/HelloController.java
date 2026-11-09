package com.example.seminar_6;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;

public class HelloController {
    @FXML protected BorderPane root;
    @FXML protected TextField tf;
    @FXML protected Label lbl1, lbl2, lbl3;
    @FXML protected TextArea ta1, ta2, ta3;
    @FXML protected ProgressBar pb1, pb2, pb3;

    @FXML
    private void initialize() {
        lbl1.setText("Faktorial");
        lbl2.setText("Mocnina");
        lbl3.setText("Fibonacci");
        pb1.setProgress(0.0);
        pb2.setProgress(0.0);
        pb3.setProgress(0.0);
        tf.setPromptText("Zadaj číslo 1 až 20");
        tf.setOnAction(e -> runAll());
    }

    @FXML
    protected void runAll() {
        try {
            int par = Integer.parseInt(tf.getText());
            if (par < 1 || par > 20) return;

            ta1.clear(); ta2.clear(); ta3.clear();
            pb1.setProgress(0); pb2.setProgress(0); pb3.setProgress(0);

            Vlakna v1 = new Vlakna("faktorial", par, ta1, pb1);
            Vlakna v2 = new Vlakna("mocnina", par, ta2, pb2);
            Vlakna v3 = new Vlakna("fibonacci", par, ta3, pb3);

            v1.setDaemon(true);
            v2.setDaemon(true);
            v3.setDaemon(true);

            v1.start();
            v2.start();
            v3.start();

            tf.clear();
        } catch (NumberFormatException e) {
            System.out.println("Zadaj číslo");
        }
    }
}