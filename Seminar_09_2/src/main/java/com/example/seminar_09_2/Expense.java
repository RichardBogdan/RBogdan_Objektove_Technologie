package com.example.seminar_09_2;

import javafx.beans.property.*;
import java.time.LocalDate;

public class Expense {
    private int id;
    private final DoubleProperty price = new SimpleDoubleProperty();
    private final ObjectProperty<LocalDate> date = new SimpleObjectProperty<>();
    private Shop shop;
    private Category category;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public double getPrice() { return price.get(); }
    public void setPrice(double p) { price.set(p); }
    public DoubleProperty priceProperty() { return price; }

    public LocalDate getDate() { return date.get(); }
    public void setDate(LocalDate d) { date.set(d); }
    public ObjectProperty<LocalDate> dateProperty() { return date; }

    public Shop getShop() { return shop; }
    public void setShop(Shop shop) { this.shop = shop; }

    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }
}
