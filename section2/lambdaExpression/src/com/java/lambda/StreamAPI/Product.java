package com.java.lambda.StreamAPI;

public class Product {
    private int id;
    private String brand;
    private double price;

    // Constructor
    public Product(int id, String brand, double price) {
        this.id = id;
        this.brand = brand;
        this.price = price;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getBrand() {
        return brand;
    }

    public double getPrice() {
        return price;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // toString method
    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", brand='" + brand + '\'' +
                ", price=" + price +
                '}';
    }
}
