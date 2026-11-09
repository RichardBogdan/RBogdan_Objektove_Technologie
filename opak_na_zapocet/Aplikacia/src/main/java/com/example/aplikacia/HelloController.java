package com.example.aplikacia;


import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

import java.security.Key;
import java.util.ArrayList;
import java.util.List;
                        //program s combobox na vybranie co za obj chcem vlozit a radio ci sa moze a button na pridanie a List na vyberanie jednotlivych hovadin a ptm odstranenie
public class HelloController {
    @FXML private Pane root;
    @FXML private ComboBox<String> comboBox;
    @FXML private RadioButton radio;
    private Kreslenie objekt;
    private List<Kreslenie> srandy = new ArrayList<>();

    @FXML
    private void initialize(){
        comboBox.setValue("Auto");
        comboBox.getItems().addAll("Auto","Motorka","Kocka");

        root.setOnKeyPressed(e -> {
            if(e.getCode() == KeyCode.DELETE) odstran();
        });
    }
    private void odstran(){
        /*for(Kreslenie o : srandy) {
            if (o.oznacene){ root.getChildren().remove(o); srandy.remove(o);}
        }   ide ale nepaci sa mu ked prechadzam a mazem zaroven*/
        for (int i = srandy.size() - 1; i >= 0; i--) {
            Kreslenie o = srandy.get(i);
            if (o.oznacene) { o.t.stop(); root.getChildren().remove(o); srandy.remove(i); }
        }

    }
    @FXML private void prepni() {
        if(radio.isSelected()){
            for(Kreslenie o: srandy){
                o.t.stop();
            }
        }
        else {
            for(Kreslenie o: srandy){
                o.t.play();
            }
        }
    }

    @FXML private void pridat_obj(){
        if(comboBox.getSelectionModel().getSelectedItem().equals("Auto")) objekt = new Auto(50,50,Color.RED,10);
        else if(comboBox.getSelectionModel().getSelectedItem().equals("Motorka")) objekt = new Motorka(50,50,Color.BLUEVIOLET,25);
        else if(comboBox.getSelectionModel().getSelectedItem().equals("Kocka")) objekt = new Kocka(50,50,Color.BLUEVIOLET,15);
        root.getChildren().add(objekt);
        srandy.add(objekt);
    }


}
