package com.example.aplikacia_3;


public class NakupnyKosik {
    protected String polozka;
    public int pocett;

    public NakupnyKosik(String polozka, int pocett){
        this.polozka=polozka;
        this.pocett=pocett;
    }

    public String toString(){
        return polozka + " " + pocett;
    }
}
