package com.shoppingcart;


public class FlatDiscount implements Discount {
    private double amount;

    public FlatDiscount(double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Flat discount amount cannot be negative.");
        }
        this.amount = Order.round(amount);
    }

    @Override
    public double calculateDiscount(double subtotal) {
        if (subtotal <= 0) {
            return 0.0;
        }
        return Math.min(amount, subtotal);
    }

    public double getAmount() {
        return amount;
    }

    @Override
    public String toString() {
        return String.format("Flat ₹%.2f Off", amount);
    }
}
