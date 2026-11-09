package com.example.aplikacia_2;

import javafx.scene.paint.Color;

public class Auto extends DopravnyProstriedok {

    public Auto(Color f, int rychlost) {
        super(f, rychlost);

    }

    @Override
    protected void vykresli() {
        super.vykresli();
        gc.setFill(f);
        gc.fillRect(2, 12, 40, 10);                    // karoséria
        gc.setFill(Color.BLACK);
        gc.fillOval(7 + obrazok * 2, 17, 10, 10);      // kolesá, posunú sa podľa obrázka
        gc.fillOval(27 + obrazok * 2, 17, 10, 10);
    }
}
