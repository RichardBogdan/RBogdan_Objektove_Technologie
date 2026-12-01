package com.example.seminar_09_2;

public class Shop {
    private final int id;
    private final String name;

    public Shop(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() { return id; }
    public String getName() { return name; }

    @Override
    public String toString() { return name; }
}
