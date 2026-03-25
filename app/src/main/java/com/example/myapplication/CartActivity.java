package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class CartActivity extends AppCompatActivity {

    private ArrayList<CartItem> cartItems;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        TextView cartTextView = findViewById(R.id.cartText);
        Button btnProceedToCheckout = findViewById(R.id.btnProceedToCheckout);

        // ✅ Get cart items from CartManager instead of intent
        cartItems = CartManager.getCartItems();

        StringBuilder sb = new StringBuilder();
        double total = 0;

        if (cartItems != null && !cartItems.isEmpty()) {
            for (CartItem item : cartItems) {
                sb.append(item.getName()).append(" - ").append(item.getPrice()).append("\n");

                // Convert price string to number
                String priceStr = item.getPrice().replace("$", "");
                total += Double.parseDouble(priceStr);
            }
            sb.append("\nTotal: $").append(total);
        } else {
            sb.append("Your cart is empty.");
        }

        cartTextView.setText(sb.toString());

        // Proceed to checkout
        btnProceedToCheckout.setOnClickListener(v -> {
            Intent intent = new Intent(CartActivity.this, CheckoutActivity.class);
            // ✅ Optionally send cart_items via intent (not needed if Checkout also uses CartManager)
            intent.putExtra("cart_items", cartItems);
            startActivity(intent);
        });
    }
}
