package com.example.aplikacia;
import javafx.scene.paint.Color;
import javafx.scene.input.KeyCode;

public class Kocka extends Kreslenie{
    protected int smer;
    protected Kocka(int w, int h, Color farba, int rychlost){
        super(w,h,farba,rychlost);
        smer = 1;
        setOnMouseClicked(e -> oznacit());
    }
    @Override
    protected void kresli() {
        gc.setFill(farba);
        gc.fillRect(12.5,12.5,25,25);

    }

    protected void pohyb(){
        switch (smer){
            case 1: setLayoutX(getLayoutX()+rychlost); break;
            case 2: setLayoutY(getLayoutY()+rychlost); break;
        }
        if (getLayoutX() > 500){ smer = 2; setLayoutX(500) ;rychlost = -rychlost;}
        else if (getLayoutX() < 50){ smer = 2; setLayoutX(50);rychlost = -rychlost;}
        else if (getLayoutY() > 500){ smer = 1; setLayoutY(500);}
        else if (getLayoutY() < 50){ smer = 1;setLayoutY(50);}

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
