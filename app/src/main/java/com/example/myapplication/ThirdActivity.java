package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ThirdActivity extends AppCompatActivity {

    private EditText etFullName, etEmail, etPassword, etConfirmPassword;
    private Button btnSignup;
    private TextView tvLogin;
    private DatabaseHelper dbHelper;
    private ImageView imgLogo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.third_activity);

        // Initialize Views
        etFullName = findViewById(R.id.etFullName);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        btnSignup = findViewById(R.id.btnSignup);
        tvLogin = findViewById(R.id.tvLogin);

        // Initialize Database
        dbHelper = new DatabaseHelper(this);

        // Signup Button Click Listener
        btnSignup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleSignup(); // Call helper method to handle signup logic
            }
        });

        // Login Text Click Listener
        tvLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                navigateToLogin(); // Call method to navigate to login
            }
        });
    }

    // Handle Signup Logic
    private void handleSignup() {
        String fullName = etFullName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String confirmPassword = etConfirmPassword.getText().toString().trim();

        // Validate Input Fields
        if (fullName.isEmpty()) {
            etFullName.setError("Full Name is required!");
            etFullName.requestFocus();
            return;
        }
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
        if (password.length() < 6) {
            etPassword.setError("Password must be at least 6 characters!");
            etPassword.requestFocus();
            return;
        }
        if (!password.equals(confirmPassword)) {
            etConfirmPassword.setError("Passwords do not match!");
            etConfirmPassword.requestFocus();
            return;
        }

        // Check if user already exists
        if (dbHelper.checkUser(email, password)) {
            Toast.makeText(ThirdActivity.this, "Email already registered!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Insert User into Database
        boolean isInserted = dbHelper.insertUser(fullName, email, password);
        if (isInserted) {
            Toast.makeText(ThirdActivity.this, "Signup Successful!", Toast.LENGTH_SHORT).show();
            navigateToLogin(); // Redirect to login page after successful signup
        } else {
            Toast.makeText(ThirdActivity.this, "Signup Failed. Try Again!", Toast.LENGTH_SHORT).show();
        }
    }

    // Navigate to Login Page
    private void navigateToLogin() {
        Intent intent = new Intent(ThirdActivity.this, FourthActivity.class);
        startActivity(intent);
        finish(); // Close Signup Activity
    }
}
