package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class NecklaceActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.necklaces_activity); // ✅ Ensure this matches your XML file name

        setupButton(R.id.btnBuyNeaklace1, "Emerald Pendant Necklace", "$250");
        setupButton(R.id.btnBuyNeaklace2, "Gold Circle Necklace", "$300");
        setupButton(R.id.btnBuyNeaklace3, "Diamond Teddy Pendant", "$200");
        setupButton(R.id.btnBuyNeaklace4, "Gold Charm Necklace", "$400");

        Button goToCartBtn = findViewById(R.id.btnGoToCart);
        goToCartBtn.setOnClickListener(v -> {
            // ✅ No intent data needed – CartActivity reads from CartManager
            Intent intent = new Intent(NecklaceActivity.this, CartActivity.class);
            startActivity(intent);
        });
    }

    private void setupButton(int buttonId, final String productName, final String productPrice) {
        Button button = findViewById(buttonId);
        button.setOnClickListener(v -> {
            // ✅ Add to shared global cart
            CartManager.addItem(new CartItem(productName, productPrice));
            Toast.makeText(NecklaceActivity.this, productName + " added to cart", Toast.LENGTH_SHORT).show();
        });
    }
}
