package com.example.zadanie_2;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;

public class Movie {
    private SimpleIntegerProperty id = new SimpleIntegerProperty();
    private SimpleStringProperty title = new SimpleStringProperty();
    private SimpleIntegerProperty length = new SimpleIntegerProperty();
    private SimpleIntegerProperty year = new SimpleIntegerProperty();
    private SimpleStringProperty link = new SimpleStringProperty();

    public Movie(int id, String title, int length, int year, String link) {
        this.id.set(id);
        this.title.set(title);
        this.length.set(length);
        this.year.set(year);
        this.link.set(link);
    }

    public SimpleIntegerProperty getId() { return id; }
    public SimpleStringProperty getTitle() { return title; }
    public SimpleIntegerProperty getLength() { return length; }
    public SimpleIntegerProperty getYear() { return year; }
    public SimpleStringProperty getLink() { return link; }

    public void setId(int id) { this.id.set(id); }
    public void setTitle(String title) { this.title.set(title); }
    public void setLength(int length) { this.length.set(length); }
    public void setYear(int year) { this.year.set(year); }
    public void setLink(String link) { this.link.set(link); }
}