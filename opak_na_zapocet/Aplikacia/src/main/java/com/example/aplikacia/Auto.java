package com.example.aplikacia;
import javafx.scene.paint.Color;
import javafx.scene.input.KeyCode;

public class Auto extends Kreslenie{
    protected Auto(int w, int h, Color farba, int rychlost){
        super(w,h,farba,rychlost);
        setOnMouseClicked(e -> oznacit());
    }
    @Override
    protected void kresli() {
        gc.setFill(farba);
        gc.fillRect(0,5,50,25);
        gc.setFill(Color.BLACK);
        gc.fillOval(5,25,10,10);
        gc.fillOval(35,25,10,10);
    }

    protected void pohyb(){
        if (getLayoutX() >= 500) rychlost = -rychlost;
        else if (getLayoutX() <= 0) rychlost = -rychlost;
        setLayoutX(getLayoutX()+rychlost);
    }

    @Override
    protected void oznacit() {
        if(!oznacene){
            oznacene = true;
            t.stop();
            gc.setFill(Color.GREEN);
            gc.fillRect(0,0,50,50);
            kresli();
            setOnKeyPressed(e -> {
                rychlost = Math.abs(rychlost);
                KeyCode k = e.getCode();
                if(k == KeyCode.A){
                    setLayoutX(getLayoutX()-rychlost);
                }
                else if(k == KeyCode.D){
                    setLayoutX(getLayoutX()+rychlost);
                }
                else if(k == KeyCode.W){
                    setLayoutY(getLayoutY()-rychlost);
                }
                else if(k == KeyCode.S){
                    setLayoutY(getLayoutY()+rychlost);
                }
            });
            requestFocus();
        }
        else {
            oznacene = false;
            t.play();
            gc.clearRect(0,0,50,50);
            kresli();
        }

    }
}
