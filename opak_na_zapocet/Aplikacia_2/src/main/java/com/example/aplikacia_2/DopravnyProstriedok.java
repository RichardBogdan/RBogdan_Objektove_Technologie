package com.example.aplikacia_2;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.util.Duration;

import java.security.Key;

public abstract class DopravnyProstriedok extends Canvas {
    protected Timeline t;
    protected GraphicsContext gc;
    protected Color f;
    protected int rychlost;
    protected int obrazok;

    protected DopravnyProstriedok(Color f, int rychlost){
        super(40,40);
        setLayoutX(50);
        setLayoutY(50 + Math.random() * 400);
        this.f = f;
        this.rychlost = rychlost;
        gc = getGraphicsContext2D();
        t = new Timeline(new KeyFrame(Duration.millis(100),e -> pohyb()));
        t.setCycleCount(Timeline.INDEFINITE);
        setFocusTraversable(true);
        setOnMouseClicked(e -> { requestFocus(); vypisinfo(); vykresli(); });
        setOnKeyPressed(e -> spracujKB(e));
        obrazok = 0;
        t.play();
    }

    private void spracujKB(KeyEvent e){
        KeyCode k = e.getCode();
        switch (k){
            case X: otocka();break;
            case W: if (getLayoutY() <= 50) break; setLayoutY(getLayoutY()-10); break;
            case S: if (getLayoutY() >= 450)break; setLayoutY(getLayoutY()+10); break;
            case O:
                if (rychlost == 0) {t.play(); rychlost++;}
                else if(rychlost < 0) rychlost--;
                else rychlost++;
                break;
            case P:
                if(rychlost == 0) t.stop();
                else if(rychlost < 0)rychlost++;
                else rychlost--;
                break;
            case DELETE: t.stop();((Pane)getParent()).getChildren().remove(this);
            case E:
                vypisinfo();

        }
    }
    protected void vypisinfo(){
        System.out.println(getClass().getSimpleName());
        System.out.println("rychlost = "+rychlost);
        System.out.println("poloha x" + getLayoutX() + " poloha y " + getLayoutY());
    }
    protected void vykresli() {
        gc.clearRect(0, 0, getWidth(), getHeight());
        if (isFocused()) {
            gc.setFill(Color.GREEN);
            gc.fillRect(0, 0, getWidth(), getHeight());
        }
    }

    protected void pohyb() {
        if (getLayoutX() >= 450 || getLayoutX() <= 0) otocka();   // 1. odraz od okraja
        setLayoutX(getLayoutX() + rychlost);                        // 2. posun
        obrazok = (obrazok + 1) % 2;                                // 3. prepni obrázok (0 → 1 → 0 ...)
        vykresli();                                                 // 4. nakresli
    }
    public void setFarba(Color f){
        this.f = f;
    }
    public void otocka(){
        rychlost = -rychlost;
    }
    public void hore(){
        if(getLayoutY() <= 50)setLayoutY(50);
        setLayoutY(getLayoutY()-10);
    }

}
