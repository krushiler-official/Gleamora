package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class FourthActivity extends AppCompatActivity {

    private EditText etEmail, etPassword;
    private Button btnLogin;
    private TextView tvSignup;
    private DatabaseHelper dbHelper;
    private ImageView imgLogo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fourth_activity);

        // Initialize Views
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvSignup = findViewById(R.id.tvSignup);
        // Initialize Database
        dbHelper = new DatabaseHelper(this);

        // Login Button Click Listener
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleLogin(); // Call helper method to handle login logic
            }
        });

        // Signup Text Click Listener
        tvSignup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                navigateToSignup(); // Navigate to Signup page
            }
        });
    }

    // Handle Login Logic
    private void handleLogin() {
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        // Validate Input Fields
        if (email.isEmpty()) {
            etEmail.setError("Email is required!");
            etEmail.requestFocus();
            return;
        }
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("Enter a valid email address!");
            etEmail.requestFocus();
            return;
        }
        if (password.isEmpty()) {
            etPassword.setError("Password is required!");
            etPassword.requestFocus();
            return;
        }

        // Check user credentials
        if (dbHelper.checkUser(email, password)) {
            Toast.makeText(FourthActivity.this, "Login Successful!", Toast.LENGTH_SHORT).show();
            navigateToDashboard(); // Redirect to Dashboard on successful login
        } else {
            Toast.makeText(FourthActivity.this, "Invalid Email or Password!", Toast.LENGTH_SHORT).show();
        }
    }

    // Navigate to Signup Page
    private void navigateToSignup() {
        Intent intent = new Intent(FourthActivity.this, ThirdActivity.class);
        startActivity(intent);
        finish(); // Close Login Activity
    }

    // Navigate to Dashboard (FifthActivity)
    private void navigateToDashboard() {
        Intent intent = new Intent(FourthActivity.this, FifthActivity.class);
        startActivity(intent);
        finish(); // Close Login Activity
    }
}
