
package com.example.wordtrainer;

import android.os.Bundle;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    private Spinner levelSpinner;
    private Spinner languageSpinner;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Больше не пропускаем регистрацию
        setContentView(R.layout.activity_register);

        levelSpinner = findViewById(R.id.levelSpinner);
        languageSpinner = findViewById(R.id.languageSpinner);

        Button registerButton = findViewById(R.id.registerButton);

        setupSpinners();

        registerButton.setOnClickListener(v -> registerUser());
    }

    private ArrayAdapter<String> createSpinnerAdapter(String[] items) {

        return new ArrayAdapter<String>(
                this,
                android.R.layout.simple_spinner_item,
                items
        ) {

            @Override
            public View getView(
                    int position,
                    View convertView,
                    ViewGroup parent) {

                TextView text = (TextView) super.getView(
                        position,
                        convertView,
                        parent
                );

                text.setTextColor(Color.rgb(129, 147, 158));
                text.setTextSize(16);

                return text;
            }

            @Override
            public View getDropDownView(
                    int position,
                    View convertView,
                    ViewGroup parent) {

                TextView text = (TextView) super.getDropDownView(
                        position,
                        convertView,
                        parent
                );

                text.setTextColor(Color.WHITE);
                text.setTextSize(16);
                text.setBackgroundColor(Color.rgb(23, 43, 58));
                text.setPadding(20, 15, 20, 15);

                return text;
            }
        };
    }

    private void setupSpinners() {

        String[] levels = {
                "A1 — Начальный"
        };

        String[] languages = {
                "🇬🇧 Английский"
        };

        ArrayAdapter<String> levelAdapter =
                createSpinnerAdapter(levels);

        levelAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        levelSpinner.setAdapter(levelAdapter);

        ArrayAdapter<String> languageAdapter =
                createSpinnerAdapter(languages);

        languageAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        languageSpinner.setAdapter(languageAdapter);
    }

    private void registerUser() {

        String selectedLevel =
                levelSpinner.getSelectedItem().toString();

        String selectedLanguage =
                languageSpinner.getSelectedItem().toString();

        SharedPreferences preferences =
                getSharedPreferences("UserProfile", MODE_PRIVATE);

        preferences.edit()
                .putString("level", selectedLevel)
                .putString("language", selectedLanguage)
                .putBoolean("registered", true)
                .apply();

        Toast.makeText(
                this,
                "Настройки сохранены!",
                Toast.LENGTH_SHORT
        ).show();

        openMainActivity();
    }

    private void openMainActivity() {

        Intent intent = new Intent(
                RegisterActivity.this,
                MainActivity.class
        );

        startActivity(intent);
        finish();
    }
}
