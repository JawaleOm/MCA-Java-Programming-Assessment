package com.shoppingcart;


public class Product {
    private int productId;
    private String productName;
    private double price;
    private int stockQuantity;

    public Product(int productId, String productName, double price, int stockQuantity) {
        if (productId <= 0) {
            throw new IllegalArgumentException("Product ID must be greater than zero.");
        }
        if (productName == null || productName.trim().isEmpty()) {
            throw new IllegalArgumentException("Product name cannot be empty.");
        }
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }
        if (stockQuantity < 0) {
            throw new IllegalArgumentException("Stock quantity cannot be negative.");
        }
        this.productId = productId;
        this.productName = productName;
        this.price = Order.round(price);
        this.stockQuantity = stockQuantity;
    }

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public void reduceStock(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity to reduce must be greater than zero.");
        }
        if (quantity > stockQuantity) {
            throw new IllegalArgumentException("Cannot reduce stock by " + quantity 
                    + ". Only " + stockQuantity + " available in stock.");
        }
        this.stockQuantity -= quantity;
    }

    @Override
    public String toString() {
        return String.format("[ID: %d] %-14s | Price: ₹%10.2f | In Stock: %d",
                productId, productName, price, stockQuantity);
    }
}
