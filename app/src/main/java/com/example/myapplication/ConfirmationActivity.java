package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ConfirmationActivity extends AppCompatActivity {

    private TextView tvPaymentMethod;
    private Button btnFinish;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.confirmation_activity);

        tvPaymentMethod = findViewById(R.id.tvPaymentMethod);
        btnFinish = findViewById(R.id.btnFinish);

        // Get selected payment method from intent
        String paymentMethod = getIntent().getStringExtra("payment_method");
        tvPaymentMethod.setText("Payment Method: " + paymentMethod);

        // Navigate to Thank You page
        btnFinish.setOnClickListener(v -> {
            Intent thankYouIntent = new Intent(ConfirmationActivity.this, ThankYouActivity.class);
            startActivity(thankYouIntent);

            // Finish current activity so user can't go back to payment
            finish();
        });
    }
}
