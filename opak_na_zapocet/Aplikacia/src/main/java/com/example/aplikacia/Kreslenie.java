package com.example.aplikacia;


import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.util.Duration;

public abstract class Kreslenie extends Canvas {
    protected int w,h;
    protected Color farba;
    protected GraphicsContext gc;
    protected Timeline t;
    protected boolean oznacene;
    protected int rychlost;

    protected Kreslenie(int w, int h, Color farba, int rychlost){
        super(w,h);
        setLayoutX(50 + Math.random() * 450);
        setLayoutY(50 + Math.random() * 450);
        this.farba = farba;
        this.rychlost = rychlost;
        t = new Timeline(new KeyFrame(Duration.millis(100),e -> pohyb()));
        t.setCycleCount(Timeline.INDEFINITE);
        t.play();
        gc = getGraphicsContext2D();
        setFocusTraversable(true);
        kresli();

    }

    abstract protected void kresli();
    abstract protected void pohyb();
    abstract protected void oznacit();
}
