package com.shoppingcart;


public class CashPayment implements Payment {
    private double cashGiven;

    public CashPayment(double cashGiven) {
        this.cashGiven = Order.round(cashGiven);
    }

    @Override
    public boolean pay(double amount) {
        if (amount <= 0) {
            System.out.println("[Payment Error] Payment amount must be greater than zero.");
            return false;
        }
        if (cashGiven < amount) {
            System.out.println(String.format("[Payment Failed] Insufficient cash given. Required: ₹%.2f, Tendered: ₹%.2f.",
                    amount, cashGiven));
            return false;
        }
        double change = Order.round(cashGiven - amount);
        System.out.println(String.format("[Payment Successful] Paid ₹%.2f in Cash. Tendered: ₹%.2f | Change Returned: ₹%.2f.",
                amount, cashGiven, change));
        return true;
    }

    @Override
    public String toString() {
        return "Cash Payment";
    }
}
