package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class EarringsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.earrings_activity);

        setupButton(R.id.btnBuyEarring1, "Gold Hoop Earrings", "$250");
        setupButton(R.id.btnBuyEarring2, "Jhumka Earrings", "$300");
        setupButton(R.id.btnBuyEarring3, "Stud Earrings", "$200");
        setupButton(R.id.btnBuyEarring4, "Dangle Earrings", "$400");

        Button goToCartBtn = findViewById(R.id.btnGoToCart);
        goToCartBtn.setOnClickListener(v -> {
            // ✅ Directly go to cart (no need to pass cart via intent)
            Intent intent = new Intent(EarringsActivity.this, CartActivity.class);
            startActivity(intent);
        });
    }

    private void setupButton(int buttonId, final String productName, final String productPrice) {
        Button button = findViewById(buttonId);
        button.setOnClickListener(v -> {
            // ✅ Add item to global cart
            CartManager.addItem(new CartItem(productName, productPrice));
            Toast.makeText(EarringsActivity.this, productName + " added to cart", Toast.LENGTH_SHORT).show();
        });
    }
}
