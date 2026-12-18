package com.example.wordtrainer;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class SettingsActivity extends AppCompatActivity {

    private SharedPreferences settings;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        settings = getSharedPreferences(
                "TrainerSettings",
                MODE_PRIVATE
        );

        Switch animationSwitch = findViewById(
                R.id.animationSwitch
        );

        animationSwitch.setChecked(
                settings.getBoolean("animationEnabled", true)
        );

        animationSwitch.setOnCheckedChangeListener(
                (button, enabled) -> settings.edit()
                        .putBoolean("animationEnabled", enabled)
                        .apply()
        );

        TextView levelText = findViewById(R.id.settingsLevel);

        SharedPreferences profile = getSharedPreferences(
                "UserProfile",
                MODE_PRIVATE
        );

        levelText.setText(
                profile.getString("level", "A1 — Начальный")
        );

        findViewById(R.id.settingsBackButton)
                .setOnClickListener(v -> finish());

        findViewById(R.id.resetProgressButton)
                .setOnClickListener(v -> confirmReset());

        findViewById(R.id.aboutButton)
                .setOnClickListener(v -> showAbout());
    }

    private void confirmReset() {
        new AlertDialog.Builder(this)
                .setTitle("Сбросить прогресс?")
                .setMessage(
                        "Все изученные слова будут удалены из словаря. " +
                                "Настройки профиля сохранятся."
                )
                .setNegativeButton("Отмена", null)
                .setPositiveButton("Сбросить", (dialog, which) -> {

                    getSharedPreferences(
                            "WordTrainer",
                            MODE_PRIVATE
                    ).edit()
                            .remove("learnedWords")
                            .apply();

                    Toast.makeText(
                            this,
                            "Прогресс сброшен",
                            Toast.LENGTH_SHORT
                    ).show();

                })
                .show();
    }

    private void showAbout() {
        new AlertDialog.Builder(this)
                .setTitle("Word Trainer")
                .setMessage(
                        "Версия 1.0\n\n" +
                                "Приложение для изучения английских слов " +
                                "с помощью карточек."
                )
                .setPositiveButton("Закрыть", null)
                .show();
    }
}