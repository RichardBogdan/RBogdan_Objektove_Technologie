package com.example.seminar_6du;

// Jeden spoločný účet. Používa ho viac vlákien naraz, preto sú všetky metódy synchronized:
// vlákno, ktoré vstúpi do jednej z nich, zamkne objekt účtu a ostatné počkajú.
public class BankovyUcet {
    private int stav;

    public BankovyUcet(int stav) {
        this.stav = stav;
    }


    public synchronized int vloz(int suma) {
        stav += suma;
        return stav;
    }

    public synchronized int vyber(int suma) {
        if (suma > stav) return -1;
        stav -= suma;
        return stav;
    }

    public synchronized int getStav() {
        return stav;
    }
}