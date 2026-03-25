package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class RingsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.rings_activity);

        setupButton(R.id.btnBuyRing1, "Gold Diamond Ring", "$250");
        setupButton(R.id.btnBuyRing2, "Diamond Ring", "$300");
        setupButton(R.id.btnBuyRing3, "Gold Ring", "$200");
        setupButton(R.id.btnBuyRing4, "Rose Gold Ring", "$400");

        Button goToCartBtn = findViewById(R.id.btnGoToCart);
        goToCartBtn.setOnClickListener(v -> {
            // ✅ No need to pass cart via intent anymore
            Intent intent = new Intent(RingsActivity.this, CartActivity.class);
            startActivity(intent);
        });
    }

    private void setupButton(int buttonId, final String productName, final String productPrice) {
        Button button = findViewById(buttonId);
        button.setOnClickListener(v -> {
            // ✅ Add to global cart using CartManager
            CartManager.addItem(new CartItem(productName, productPrice));
            Toast.makeText(RingsActivity.this, productName + " added to cart", Toast.LENGTH_SHORT).show();
        });
    }
}
