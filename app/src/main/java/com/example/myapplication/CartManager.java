package com.example.myapplication;

import java.util.ArrayList;

public class CartManager {
    private static final ArrayList<CartItem> cartItems = new ArrayList<>();

    public static void addItem(CartItem item) {
        cartItems.add(item);
    }

    public static ArrayList<CartItem> getCartItems() {
        return cartItems;
    }

    public static void clearCart() {
        cartItems.clear();
    }
}
