
package com.example.wordtrainer;

import android.os.Bundle;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DictionaryActivity extends AppCompatActivity {

    private LinearLayout wordsContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dictionary);

        wordsContainer = findViewById(R.id.wordsContainer);

        // Кнопка возврата со стрелкой
        ImageButton backButton = findViewById(R.id.backButton);

        backButton.setOnClickListener(v -> finish());

        loadWords();
    }

    // Загрузка изученных слов
    private void loadWords() {

        wordsContainer.removeAllViews();

        SharedPreferences preferences =
                getSharedPreferences("WordTrainer", MODE_PRIVATE);

        String savedWords =
                preferences.getString("learnedWords", "");

        if (savedWords.isEmpty()) {
            showEmptyMessage();
            return;
        }

        String[] indexes = savedWords.split(",");

        for (String item : indexes) {

            try {
                int index = Integer.parseInt(item);

                if (index >= 0 &&
                        index < MainActivity.WORDS.length) {

                    addWord(index);
                }

            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }
    }

    // Добавление слова в список
    private void addWord(int index) {

        String english = MainActivity.WORDS[index][0];
        String russian = MainActivity.WORDS[index][1];

        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.VERTICAL);
        row.setPadding(dp(18), dp(15), dp(18), dp(15));

        GradientDrawable background = new GradientDrawable();
        background.setColor(Color.rgb(19, 32, 36));
        background.setCornerRadius(dp(18));
        background.setStroke(dp(2), Color.rgb(48, 65, 75));

        row.setBackground(background);

        LinearLayout.LayoutParams rowParams =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );

        rowParams.setMargins(0, 0, 0, dp(10));

        row.setLayoutParams(rowParams);

        // Горизонтальная строка
        LinearLayout horizontal = new LinearLayout(this);
        horizontal.setOrientation(LinearLayout.HORIZONTAL);
        horizontal.setGravity(Gravity.CENTER_VERTICAL);

        // Английское слово
        TextView wordText = new TextView(this);
        wordText.setText(english);
        wordText.setTextColor(Color.WHITE);
        wordText.setTextSize(23);
        wordText.setTypeface(null, Typeface.BOLD);

        LinearLayout.LayoutParams wordParams =
                new LinearLayout.LayoutParams(
                        0,
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        1
                );

        horizontal.addView(wordText, wordParams);

        // Кнопка перевода
        Button translateButton = new Button(this);
        translateButton.setText("Перевод");
        translateButton.setTextColor(Color.WHITE);
        translateButton.setTextSize(12);
        translateButton.setAllCaps(false);
        translateButton.setBackgroundTintList(null);

        GradientDrawable buttonBackground =
                new GradientDrawable();

        buttonBackground.setColor(Color.rgb(32, 169, 234));
        buttonBackground.setCornerRadius(dp(15));

        translateButton.setBackground(buttonBackground);

        horizontal.addView(translateButton);

        // Русский перевод
        TextView translationText = new TextView(this);
        translationText.setText(russian);
        translationText.setTextColor(
                Color.rgb(100, 190, 225)
        );
        translationText.setTextSize(17);
        translationText.setPadding(0, dp(12), 0, 0);
        translationText.setVisibility(View.GONE);

        // Показать или скрыть перевод
        translateButton.setOnClickListener(v -> {

            if (translationText.getVisibility() == View.GONE) {

                translationText.setVisibility(View.VISIBLE);
                translateButton.setText("Скрыть");

            } else {

                translationText.setVisibility(View.GONE);
                translateButton.setText("Перевод");
            }
        });

        row.addView(horizontal);
        row.addView(translationText);

        wordsContainer.addView(row);
    }

    // Сообщение, если словарь пуст
    private void showEmptyMessage() {

        TextView emptyText = new TextView(this);

        emptyText.setText(
                "Твой словарь пока пуст.\n\n" +
                        "Изучай слова в карточках — " +
                        "и они будут появляться здесь!"
        );

        emptyText.setTextColor(Color.rgb(145, 165, 175));
        emptyText.setTextSize(18);
        emptyText.setGravity(Gravity.CENTER);
        emptyText.setPadding(
                dp(20), dp(70), dp(20), dp(20)
        );

        wordsContainer.addView(emptyText);
    }

    // Перевод dp в пиксели
    private int dp(int value) {

        return (int) (value *
                getResources().getDisplayMetrics().density);
    }

    // Обновление словаря при возвращении на экран
    @Override
    protected void onResume() {
        super.onResume();
        loadWords();
    }
}
