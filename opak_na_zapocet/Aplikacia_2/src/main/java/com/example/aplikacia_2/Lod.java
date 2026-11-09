package com.example.aplikacia_2;

import javafx.scene.paint.Color;

public class Lod extends DopravnyProstriedok {

    public Lod(Color f, int rychlost) {
        super(f, rychlost);

    }
    @Override
    protected void vykresli() {
        super.vykresli();
        gc.setFill(f);
        gc.fillRect(2, 12, 30, 20);
        gc.fillRect(2,6,10,7);
        gc.setFill(Color.GRAY);
        gc.fillOval(3+obrazok*3+obrazok*3,0,5,5);
    }
}
