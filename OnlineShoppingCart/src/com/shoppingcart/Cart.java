package com.shoppingcart;

import java.util.ArrayList;

public class Cart {
    private Customer customer;
    private ArrayList<CartItem> items;

    public Cart(Customer customer) {
        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null.");
        }
        this.customer = customer;
        this.items = new ArrayList<CartItem>();
    }

    public void addItem(Product product, int quantity) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null.");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero.");
        }

        CartItem existingItem = findItemByProductId(product.getProductId());
        int currentInCart = (existingItem != null) ? existingItem.getQuantity() : 0;
        int totalRequested = currentInCart + quantity;

        if (totalRequested > product.getStockQuantity()) {
            throw new IllegalArgumentException("Cannot add " + quantity + " items. Available stock: "
                    + product.getStockQuantity() + " (already in cart: " + currentInCart + ").");
        }

        if (existingItem != null) {
            existingItem.setQuantity(totalRequested);
        } else {
            items.add(new CartItem(product, quantity));
        }
    }

    public void addItem(Product product) {
        addItem(product, 1);
    }

    public void removeItem(int productId) {
        CartItem item = findItemByProductId(productId);
        if (item == null) {
            throw new IllegalArgumentException("Product with ID " + productId + " is not in the cart.");
        }
        items.remove(item);
    }

    public void updateQuantity(int productId, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero. To remove, use option 3.");
        }
        CartItem item = findItemByProductId(productId);
        if (item == null) {
            throw new IllegalArgumentException("Product with ID " + productId + " is not in the cart.");
        }
        if (quantity > item.getProduct().getStockQuantity()) {
            throw new IllegalArgumentException("Cannot update to " + quantity + ". Only "
                    + item.getProduct().getStockQuantity() + " items available in stock.");
        }
        item.setQuantity(quantity);
    }

    public double calculateSubtotal() {
        double subtotal = 0.0;
        for (CartItem item : items) {
            subtotal += item.getSubtotal();
        }
        return Order.round(subtotal);
    }

    public void clearCart() {
        items.clear();
    }

    private CartItem findItemByProductId(int productId) {
        for (CartItem item : items) {
            if (item.getProduct().getProductId() == productId) {
                return item;
            }
        }
        return null;
    }

    public ArrayList<CartItem> getItems() {
        return new ArrayList<CartItem>(items);
    }

    public Customer getCustomer() {
        return customer;
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }
}
