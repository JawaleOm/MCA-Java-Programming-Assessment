package com.shoppingcart;


public class PercentageDiscount implements Discount {
    private double percent;

    public PercentageDiscount(double percent) {
        if (percent < 0 || percent > 100) {
            throw new IllegalArgumentException("Percentage discount must be between 0 and 100.");
        }
        this.percent = percent;
    }

    @Override
    public double calculateDiscount(double subtotal) {
        if (subtotal <= 0) {
            return 0.0;
        }
        double discount = Order.round((subtotal * percent) / 100.0);
        return Math.min(discount, subtotal);
    }

    public double getPercent() {
        return percent;
    }

    @Override
    public String toString() {
        return String.format("%.1f%% Off", percent);
    }
}
