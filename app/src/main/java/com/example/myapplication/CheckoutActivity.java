package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class CheckoutActivity extends AppCompatActivity {

    private TextView tvProductName, tvProductPrice;
    private Button btnConfirmPurchase;
    private ArrayList<CartItem> cartItems;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.checkout_activity);

        tvProductName = findViewById(R.id.tvProductName);
        tvProductPrice = findViewById(R.id.tvProductPrice);
        btnConfirmPurchase = findViewById(R.id.btnConfirmPurchase);

        // Get Cart Items from Intent
        cartItems = (ArrayList<CartItem>) getIntent().getSerializableExtra("cart_items");

        if (cartItems != null && !cartItems.isEmpty()) {
            StringBuilder names = new StringBuilder();
            StringBuilder prices = new StringBuilder();
            int totalPrice = 0;

            for (CartItem item : cartItems) {
                names.append(item.getName()).append("\n");
                prices.append(item.getPrice()).append("\n");

                // Remove $ and parse price
                totalPrice += Integer.parseInt(item.getPrice().replace("$", ""));
            }

            tvProductName.setText(names.toString().trim());
            tvProductPrice.setText("Total: $" + totalPrice);
        }

        // Confirm Purchase
        btnConfirmPurchase.setOnClickListener(v -> {
            Intent paymentIntent = new Intent(CheckoutActivity.this, PaymentActivity.class);
            paymentIntent.putExtra("cart_items", cartItems); // Pass the full cart to PaymentActivity
            startActivity(paymentIntent);
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        });
    }
}
