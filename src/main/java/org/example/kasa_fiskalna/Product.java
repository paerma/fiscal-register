package org.example.kasa_fiskalna;

public class Product {
    int id;
    String name;
    double price;
    Boolean onWeight;

    public Product(int id, String name, double price, Boolean onWeight) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.onWeight = onWeight;
    }
    @Override
    public String toString() {
        return name + " - " + price + " zł";
    }
}