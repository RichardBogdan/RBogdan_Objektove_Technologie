package com.example.aplikacia;
import javafx.scene.paint.Color;


public class Motorka extends Kreslenie {
    protected Motorka(int w, int h, Color farba, int rychlost) {
        super(w, h, farba, rychlost);
        setOnMouseClicked(e -> oznacit());
    }

    @Override
    protected void kresli() {
        gc.setFill(farba);
        gc.fillRect(5, 5, 40, 10);
        gc.setFill(Color.BLACK);
        gc.fillOval(5, 25, 10, 10);
        gc.fillOval(35, 25, 10, 10);
    }

    @Override
    protected void pohyb() {
        if (getLayoutY() >= 500) rychlost = -rychlost;
        else if (getLayoutY() <= 50) rychlost = -rychlost;
        setLayoutY(getLayoutY() + rychlost);
    }

    @Override
    protected void oznacit() {
        if (!oznacene) {
            oznacene = true;
            t.stop();
            gc.setFill(Color.YELLOWGREEN);
            gc.fillRect(0, 0, 50, 50);
            kresli();
        }
        else{
            oznacene = false;
            t.play();
            gc.clearRect(0,0,50,50);
            kresli();}

    }
}
