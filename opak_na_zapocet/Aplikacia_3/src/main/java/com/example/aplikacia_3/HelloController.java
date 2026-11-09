package com.example.aplikacia_3;


import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;

import java.util.LinkedList;

public class HelloController {

    @FXML TextField tf1,tf2;
    @FXML Label lbl;
    @FXML ListView<NakupnyKosik> list;
    @FXML Pane root;
    private NakupnyKosik n;
    private ObservableList<NakupnyKosik> items = FXCollections.observableArrayList();
    private int pocet;

    @FXML public void initialize(){
        tf1.setPromptText("Zadaj one");
        tf2.setPromptText("Zadaj cislo");
        lbl.setText("Počet onych: " + pocet);
        list.setItems(items);

        tf1.setOnAction(e -> add());
        tf2.setOnAction(e -> add());

        list.setOnKeyPressed(e -> {
            if(e.getCode() == KeyCode.DELETE) delete();
        });
    }

    @FXML private void add(){
        String one = tf1.getText();
        String druhe = tf2.getText();
        if(!one.isEmpty() && !druhe.isEmpty()){
            try {
                int cislo =Integer.parseInt(druhe);
                items.add(new NakupnyKosik(one,cislo));
                update();
                tf1.clear();
                tf2.clear();
            }
            catch (Exception e){
                return;
            }

        }

    }
    @FXML private void delete() {
        NakupnyKosik odstranit = list.getSelectionModel().getSelectedItem();
        if (odstranit == null) return;
        items.remove(odstranit);
        update();
    }
    private void update(){
        pocet = 0;
        for(NakupnyKosik i: items){
            pocet += i.pocett;
        }
        lbl.setText("Počet onych: "+pocet);
    }

}
