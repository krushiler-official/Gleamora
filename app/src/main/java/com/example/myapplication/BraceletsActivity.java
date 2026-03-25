package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class BraceletsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.bracelets_activity);

        setupButton(R.id.btnBuyBracelet1, "Gold Chain Bracelet", "$250");
        setupButton(R.id.btnBuyBracelet2, "Charm Bracelet", "$300");
        setupButton(R.id.btnBuyBracelet3, "Beaded Bracelet", "$200");
        setupButton(R.id.btnBuyBracelet4, "Link Bracelet", "$400");

        Button goToCartBtn = findViewById(R.id.btnGoToCart);
        goToCartBtn.setOnClickListener(v -> {
            // ✅ Open cart without passing data — CartManager handles it globally
            Intent intent = new Intent(BraceletsActivity.this, CartActivity.class);
            startActivity(intent);
        });
    }

    private void setupButton(int buttonId, final String productName, final String productPrice) {
        Button button = findViewById(buttonId);
        button.setOnClickListener(v -> {
            // ✅ Add to shared global cart
            CartManager.addItem(new CartItem(productName, productPrice));
            Toast.makeText(BraceletsActivity.this, productName + " added to cart", Toast.LENGTH_SHORT).show();
        });
    }
}
