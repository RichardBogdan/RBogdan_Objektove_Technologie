package com.example.seminar_09;

import javafx.beans.property.*;

public class Product {
    private int id;
    private final StringProperty name = new SimpleStringProperty();
    private final DoubleProperty price = new SimpleDoubleProperty();
    private final IntegerProperty quantity = new SimpleIntegerProperty();
    private Category category;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name.get(); }
    public void setName(String n) { name.set(n); }
    public StringProperty nameProperty() { return name; }

    public double getPrice() { return price.get(); }
    public void setPrice(double p) { price.set(p); }
    public DoubleProperty priceProperty() { return price; }

    public int getQuantity() { return quantity.get(); }
    public void setQuantity(int q) { quantity.set(q); }
    public IntegerProperty quantityProperty() { return quantity; }

    public Category getCategory() { return category; }
    public void setCategory(Category c) { category = c; }
}