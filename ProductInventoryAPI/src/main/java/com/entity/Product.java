package com.entity;

public class Product {
	private int id;
    private String productName;
    private double price;
    private int stockQuantity;

    // Constructor
    public Product(int id, String productName, double price, int stockQuantity) {
        this.id = id;
        this.productName = productName;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getStockQuantity() { return stockQuantity; }
    public void setStockQuantity(int stockQuantity) { this.stockQuantity = stockQuantity; }

    // Helper Method: Object ko custom JSON string string format mai convert karne ke liye
    public String toJsonString() {
        return String.format("{\"id\":%d, \"productName\":\"%s\", \"price\":%.2f, \"stockQuantity\":%d}", 
                id, productName, price, stockQuantity);
    }

}
