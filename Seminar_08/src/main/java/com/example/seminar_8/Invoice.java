package com.example.seminar_8;

import javafx.beans.property.*;

public class Invoice {

    //t1
    private SimpleIntegerProperty id = new SimpleIntegerProperty();
    private SimpleStringProperty date = new SimpleStringProperty();
    private SimpleStringProperty status = new SimpleStringProperty();

    private SimpleDoubleProperty price = new SimpleDoubleProperty();
    private SimpleIntegerProperty quantity = new SimpleIntegerProperty();
    private SimpleStringProperty name = new SimpleStringProperty();
    private SimpleStringProperty category = new SimpleStringProperty();

    public Invoice(int id, String date, String status, Double price, int quantity, String name, String category){
        this.id.set(id);
        this.date.set(date);
        this.status.set(status);
        this.price.set(price);
        this.quantity.set(quantity);
        this.name.set(name);
        this.category.set(category);
    }
    //t1
    public IntegerProperty getIdProperty() { return id; }
    public StringProperty getDateProperty() { return date; }
    public StringProperty getStatusProperty() { return status; }

    //t2
    public DoubleProperty getPriceProperty() { return price; }
    public IntegerPropertyBase getQuantityProperty() { return quantity; }
    public StringProperty getNameProperty() { return name; }
    public StringProperty getCategoryProperty() { return category; }

    //t1
    public void setIdProperty(int id) { this.id.set(id); }
    public void setDateProperty(String date) { this.date.set(date); }
    public void setStatusProperty(String status) { this.status.set(status)  ; }

    //t2
    public void setPriceProperty(Double price) { this.price.set(price); }
    public void setQuantityProperty(int quantity) { this.quantity.set(quantity); }
    public void setNameProperty(String name) { this.name.set(name)  ; }
    public void setCategoryProperty(String category) { this.category.set(category)  ; }

}
