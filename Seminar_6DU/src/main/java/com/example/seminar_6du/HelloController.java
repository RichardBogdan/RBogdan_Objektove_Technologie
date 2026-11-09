package com.example.seminar_6du;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;

public class HelloController {
    @FXML protected BorderPane root;
    @FXML protected TextField tf1, tf2;
    @FXML protected Label balance;
    @FXML protected ComboBox<String> comboBox;
    @FXML protected TextArea ta;

    private BankovyUcet ucet;
    private int dalsieId = 1;

    @FXML
    protected void initialize() {
        comboBox.getItems().addAll("Vklad", "Výber");
        comboBox.setValue("Vklad");
        tf1.setPromptText("Počiatočný zostatok");
        tf2.setPromptText("Suma operácie");
        balance.setText("0 €");
    }


    @FXML
    protected void createAccount() {
        try {
            int suma = Integer.parseInt(tf1.getText());
            if (suma < 0) throw new NumberFormatException();
            ucet = new BankovyUcet(suma);
            dalsieId = 1;
            ta.clear();
            ta.appendText("Účet vytvorený, zostatok " + suma + " €\n");
            balance.setText(ucet.getStav() + " €");
            tf1.clear();
        } catch (NumberFormatException e) {
            ta.appendText("Zadaj počiatočný zostatok (celé číslo od 0)\n");
        }
    }


    @FXML
    protected void runOne() {
        if (ucet == null) {
            ta.appendText("Najprv vytvor účet\n");
            return;
        }
        try {
            int suma = Integer.parseInt(tf2.getText());
            if (suma <= 0) throw new NumberFormatException();
            spusti(comboBox.getValue(), suma);
            tf2.clear();
        } catch (NumberFormatException e) {
            ta.appendText("Zadaj sumu operácie (kladné celé číslo)\n");
        }
    }

    @FXML
    protected void runFive() {
        if (ucet == null) {
            ta.appendText("Najprv vytvor účet\n");
            return;
        }
        for (int i = 0; i < 5; i++) {
            String operacia = Math.random() < 0.5 ? "Vklad" : "Výber";
            int suma = 1 + (int) (Math.random() * 500);
            spusti(operacia, suma);
        }
    }

    private void spusti(String operacia, int suma) {
        Zamestnanec z = new Zamestnanec(dalsieId++, ucet, operacia, suma, ta, balance);
        z.setDaemon(true);
        z.start();
    }
}