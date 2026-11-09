package com.example.aplikacia_5;


import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;

public class HelloController {
    @FXML protected Pane root;
    @FXML protected TextArea ta;
    @FXML protected TextField tf;
    @FXML protected Vlakna v;

    @FXML protected void initialize(){
        tf.setOnAction(e -> odoslat());
    }

    @FXML private void odoslat(){
        ta.clear();
        v = new Vlakna(ta,tf.getText());
        v.setDaemon(true);
        v.start();
        tf.requestFocus();
        tf.clear();
    }
}
