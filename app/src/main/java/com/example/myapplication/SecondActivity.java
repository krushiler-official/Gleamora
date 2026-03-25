package com.example.myapplication;

import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class SecondActivity extends AppCompatActivity {

    private Spinner languageSpinner;
    private String[] languages = {"English", "Hindi", "Gujarati","chinese"};
    private boolean isLanguageChanged = false;  // To track language changes

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.second_activity);

        // Initialize UI elements
        TextView sloganText = findViewById(R.id.sloganText);
        Button btnSignup = findViewById(R.id.btnSignup);
        Button btnLogin = findViewById(R.id.btnLogin);
        languageSpinner = findViewById(R.id.languageSpinner);

        // Setup Language Spinner
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, languages);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        languageSpinner.setAdapter(adapter);

        // Handle language change
        languageSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, android.view.View view, int position, long id) {
                switch (position) {
                    case 0:
                        changeLanguage("en"); // English
                        break;
                    case 1:
                        changeLanguage("hi"); // Hindi
                        break;
                    case 2:
                        changeLanguage("gu"); // Gujarati
                        break;
                    case 3:
                        changeLanguage("zh");
                        break;
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Do nothing when no language is selected
            }
        });

        // Signup Button Click Listener
        btnSignup.setOnClickListener(v -> openSignupPage());

        // Login Button Click Listener
        btnLogin.setOnClickListener(v -> openLoginPage());

        // Handle back press with animation
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                finish();
                overridePendingTransition(android.R.anim.slide_in_left, android.R.anim.slide_out_right);
            }
        });
    }

    // Open Signup Page
    private void openSignupPage() {
        Intent intent = new Intent(SecondActivity.this, ThirdActivity.class);
        startActivity(intent);
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }

    // Open Login Page
    private void openLoginPage() {
        Intent intent = new Intent(SecondActivity.this, FourthActivity.class);
        startActivity(intent);
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }

    // Change App Language
    private void changeLanguage(String languageCode) {
        if (!isCurrentLocale(languageCode)) {
            Locale locale = new Locale(languageCode);
            Locale.setDefault(locale);
            Resources resources = getResources();
            Configuration config = resources.getConfiguration();
            DisplayMetrics dm = resources.getDisplayMetrics();
            config.setLocale(locale);
            resources.updateConfiguration(config, dm);

            // Mark language as changed
            isLanguageChanged = true;

            // Refresh the activity only if language changes
            recreate(); // Correct way to refresh activity
        }
    }

    // Check if the current locale matches the selected language
    private boolean isCurrentLocale(String languageCode) {
        Locale currentLocale = getResources().getConfiguration().locale;
        return currentLocale.getLanguage().equals(languageCode);
    }

    @Override
    protected void onResume() {
        super.onResume();

        // Prevent reloading if language was not changed
        if (isLanguageChanged) {
            isLanguageChanged = false; // Reset the flag
        }
    }
}
