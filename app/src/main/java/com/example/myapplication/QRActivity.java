package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class QRActivity extends AppCompatActivity {

    private Button btnPaymentDone;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_qr);

        btnPaymentDone = findViewById(R.id.btnPaymentDone);

        btnPaymentDone.setOnClickListener(v -> {
            Intent intent = new Intent(QRActivity.this, ConfirmationActivity.class);
            intent.putExtra("payment_method", "PayPal");
            startActivity(intent);
            finish(); // Close QRActivity
        });
    }
}
