package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class PaymentActivity extends AppCompatActivity {

    private RadioGroup radioGroupPayment;
    private Button btnProceedToPayment;
    private String selectedPaymentMethod = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.payment_activity);

        radioGroupPayment = findViewById(R.id.radioGroupPayment);
        btnProceedToPayment = findViewById(R.id.btnProceedToPayment);

        // Detect payment method selection
        radioGroupPayment.setOnCheckedChangeListener((group, checkedId) -> {
            RadioButton selectedRadioButton = findViewById(checkedId);
            if (selectedRadioButton != null) {
                selectedPaymentMethod = selectedRadioButton.getText().toString();
            }
        });

        // Handle Proceed to Payment
        btnProceedToPayment.setOnClickListener(v -> {
            if (selectedPaymentMethod.isEmpty()) {
                Toast.makeText(PaymentActivity.this, "Please select a payment method", Toast.LENGTH_SHORT).show();
            } else if (selectedPaymentMethod.equals("PayPal")) {
                // Open QR Payment Screen for PayPal
                Intent qrIntent = new Intent(PaymentActivity.this, QRActivity.class);
                startActivity(qrIntent);
            } else {
                // Credit Card or Cash on Delivery goes directly to Confirmation
                Intent intent = new Intent(PaymentActivity.this, ConfirmationActivity.class);
                intent.putExtra("payment_method", selectedPaymentMethod);
                startActivity(intent);
            }
        });
    }
}
