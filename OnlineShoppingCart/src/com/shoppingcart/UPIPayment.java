package com.shoppingcart;

public class UPIPayment implements Payment {
    private String upiId;

    public UPIPayment(String upiId) {
        this.upiId = upiId;
    }

    @Override
    public boolean pay(double amount) {
        if (amount <= 0) {
            System.out.println("[Payment Error] Payment amount must be greater than zero.");
            return false;
        }
        if (upiId == null || !upiId.contains("@") || upiId.indexOf("@") == 0 || upiId.indexOf("@") == upiId.length() - 1) {
            System.out.println("[Payment Failed] Invalid UPI ID. Format must be username@bank (e.g., student@okaxis).");
            return false;
        }
        System.out.println(String.format("[Payment Successful] ₹%.2f transferred successfully via UPI ID: %s.",
                amount, upiId));
        return true;
    }

    @Override
    public String toString() {
        return "UPI Payment";
    }
}
