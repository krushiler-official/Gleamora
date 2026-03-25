package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

public class FifthActivity extends AppCompatActivity {

    private ImageView imgRings, imgNecklaces, imgEarrings, imgBracelets;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fifth_activity);

        // Initialize Images
        imgRings = findViewById(R.id.imgRings);
        imgNecklaces = findViewById(R.id.imgNecklaces);
        imgEarrings = findViewById(R.id.imgEarrings);
        imgBracelets = findViewById(R.id.imgBracelets);

        // Set Click Listeners for Each Category
        imgRings.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(FifthActivity.this, RingsActivity.class);
                startActivity(intent);
            }
        });

        imgNecklaces.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(FifthActivity.this, NecklaceActivity.class);
                startActivity(intent);
            }
        });

        imgEarrings.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(FifthActivity.this, EarringsActivity.class);
                startActivity(intent);
            }
        });

        imgBracelets.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(FifthActivity.this, BraceletsActivity.class);
                startActivity(intent);
            }
        });
    }
}
