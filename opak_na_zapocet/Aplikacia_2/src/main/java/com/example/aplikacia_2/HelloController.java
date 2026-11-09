package com.example.aplikacia_2;

import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

public class HelloController {
    @FXML private Pane root;
    private DopravnyProstriedok dp;

    @FXML private void pridaj(){
        dp = new Auto(Color.RED,10);
        root.getChildren().add(dp);
        dp = new Lod(Color.BLUE,5);
        root.getChildren().add(dp);
    }

    @FXML private void zmenaFarby(){
        for(int i = 0; i < root.getChildren().size(); i++){
            Node my = root.getChildren().get(i);
            if(my instanceof Lod) ((Lod)my).setFarba(Color.RED);
        }
    }

    @FXML private void posunHore(){
        for(int i = 0; i < root.getChildren().size(); i++){
            Node my = root.getChildren().get(i);
            if (my instanceof DopravnyProstriedok)
            ((DopravnyProstriedok)my).hore();
        }
    }
}
