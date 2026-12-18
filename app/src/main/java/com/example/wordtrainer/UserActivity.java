
package com.example.wordtrainer;

import android.os.Bundle;
import android.content.SharedPreferences;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.HashSet;

public class UserActivity extends AppCompatActivity {

    private TextView wordsCountText;
    private TextView levelText;
    private TextView languageText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user);

        wordsCountText = findViewById(R.id.wordsCountText);
        levelText = findViewById(R.id.levelText);
        languageText = findViewById(R.id.languageText);

        ImageButton backButton = findViewById(R.id.backButton);

        backButton.setOnClickListener(v -> finish());

        loadUserData();
    }

    private void loadUserData() {

        // Получаем изученные слова
        SharedPreferences wordPreferences =
                getSharedPreferences("WordTrainer", MODE_PRIVATE);

        String savedWords =
                wordPreferences.getString("learnedWords", "");

        // Считаем уникальные корректные индексы слов
        HashSet<Integer> learnedIndexes = new HashSet<>();

        if (!savedWords.trim().isEmpty()) {

            String[] indexes = savedWords.split(",");

            for (String item : indexes) {

                try {
                    int index = Integer.parseInt(item.trim());

                    if (index >= 0 &&
                            index < MainActivity.WORDS.length) {
                        learnedIndexes.add(index);
                    }

                } catch (NumberFormatException e) {
                    e.printStackTrace();
                }
            }
        }

        wordsCountText.setText(
                String.valueOf(learnedIndexes.size())
        );

        // Получаем уровень и язык
        SharedPreferences userPreferences =
                getSharedPreferences("UserProfile", MODE_PRIVATE);

        String level = userPreferences.getString(
                "level", "A1 — Начальный"
        );

        String language = userPreferences.getString(
                "language", "🇬🇧 Английский"
        );

        levelText.setText(level);
        languageText.setText(language);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadUserData();
    }
}
