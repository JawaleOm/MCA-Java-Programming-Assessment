package com.shoppingcart;


public class CartItem {
    private Product product;
    private int quantity;

    public CartItem(Product product, int quantity) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null.");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero.");
        }
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero.");
        }
        this.quantity = quantity;
    }

    public double getSubtotal() {
        return Order.round(product.getPrice() * quantity);
    }

    @Override
    public String toString() {
        return String.format("[ID: %d] %-14s | Price: ₹%10.2f | Qty: %-2d | Subtotal: ₹%10.2f",
                product.getProductId(), product.getProductName(),
                product.getPrice(), quantity, getSubtotal());
    }
}
