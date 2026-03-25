// CartItem.java
package com.example.myapplication;

import java.io.Serializable;

public class CartItem implements Serializable {
    private String name;
    private String price;

    public CartItem(String name, String price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public String getPrice() {
        return price;
    }
}
