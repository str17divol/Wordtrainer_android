package com.example.wordtrainer;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public class MainActivity extends AppCompatActivity {

    private TextView wordText;
    private TextView feedbackText;
    private EditText answerInput;
    private Button checkButton;
    private Button nextButton;
    private LinearLayout card;

    // Слова для карточек и словаря
    public static final String[][] WORDS = {

            {"Apple", "яблоко"}, {"House", "дом"},
            {"Book", "книга"}, {"Water", "вода"},
            {"School", "школа"}, {"Friend", "друг"},
            {"Family", "семья"}, {"Dog", "собака"},
            {"Cat", "кошка"}, {"Car", "машина"},
            {"Table", "стол"}, {"Chair", "стул"},
            {"Window", "окно"}, {"Door", "дверь"},
            {"Phone", "телефон"}, {"Computer", "компьютер"},
            {"Pen", "ручка"}, {"Bag", "сумка"},
            {"Bed", "кровать"}, {"Key", "ключ"},
            {"Mother", "мама"}, {"Father", "папа"},
            {"Brother", "брат"}, {"Sister", "сестра"},
            {"Child", "ребёнок"}, {"Man", "мужчина"},
            {"Woman", "женщина"}, {"Boy", "мальчик"},
            {"Girl", "девочка"}, {"Teacher", "учитель"},
            {"Bread", "хлеб"}, {"Milk", "молоко"},
            {"Cheese", "сыр"}, {"Egg", "яйцо"},
            {"Meat", "мясо"}, {"Fish", "рыба"},
            {"Rice", "рис"}, {"Banana", "банан"},
            {"Orange", "апельсин"}, {"Coffee", "кофе"},
            {"Sun", "солнце"}, {"Moon", "луна"},
            {"Star", "звезда"}, {"Tree", "дерево"},
            {"Flower", "цветок"}, {"River", "река"},
            {"Sea", "море"}, {"Mountain", "гора"},
            {"Rain", "дождь"}, {"Snow", "снег"},
            {"Go", "идти"}, {"Come", "приходить"},
            {"Eat", "есть"}, {"Drink", "пить"},
            {"Read", "читать"}, {"Write", "писать"},
            {"Speak", "говорить"}, {"Listen", "слушать"},
            {"Sleep", "спать"}, {"Work", "работать"},
            {"Good", "хороший"}, {"Bad", "плохой"},
            {"Big", "большой"}, {"Small", "маленький"},
            {"Beautiful", "красивый"}, {"Happy", "счастливый"},
            {"Sad", "грустный"}, {"Hot", "горячий"},
            {"Cold", "холодный"}, {"New", "новый"},
            {"Day", "день"}, {"Night", "ночь"},
            {"Morning", "утро"}, {"Evening", "вечер"},
            {"Today", "сегодня"}, {"Tomorrow", "завтра"},
            {"Yesterday", "вчера"}, {"Home", "дом"},
            {"Shop", "магазин"}, {"Park", "парк"},
            {"Head", "голова"}, {"Hand", "рука"},
            {"Eye", "глаз"}, {"Foot", "ступня"},
            {"Face", "лицо"}, {"Shirt", "рубашка"},
            {"Shoes", "обувь"}, {"Dress", "платье"},
            {"Coat", "пальто"}, {"Hat", "шляпа"},
            {"Money", "деньги"}, {"Time", "время"},
            {"Love", "любовь"}, {"Friendship", "дружба"},
            {"Music", "музыка"}, {"Sport", "спорт"},
            {"Language", "язык"}, {"Country", "страна"},
            {"City", "город"}, {"World", "мир"}
    };

    private final List<Integer> shuffledWords = new ArrayList<>();

    private int currentPosition = 0;
    private int currentIndex = 0;
    private boolean answered = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        wordText = findViewById(R.id.wordText);
        feedbackText = findViewById(R.id.feedbackText);
        answerInput = findViewById(R.id.answerInput);

        checkButton = findViewById(R.id.checkButton);
        nextButton = findViewById(R.id.nextButton);
        card = findViewById(R.id.card);

        shuffleWords();
        showWord();

        // Проверка ответа
        checkButton.setOnClickListener(v -> checkAnswer());

        // Следующее слово
        nextButton.setOnClickListener(v -> nextWord());

        // Открытие словаря
        findViewById(R.id.dictionaryButton).setOnClickListener(v -> {

            Intent intent = new Intent(
                    MainActivity.this,
                    DictionaryActivity.class
            );

            startActivity(intent);
        });

        // Открытие профиля
        findViewById(R.id.profileButton).setOnClickListener(v -> {

            Intent intent = new Intent(
                    MainActivity.this,
                    UserActivity.class
            );

            startActivity(intent);
        });

        // Открытие настроек
        findViewById(R.id.settingsButton).setOnClickListener(v -> {

            Intent intent = new Intent(
                    MainActivity.this,
                    SettingsActivity.class
            );

            startActivity(intent);
        });
    }

    // Перемешивание слов
    private void shuffleWords() {

        int previousWord = -1;

        if (!shuffledWords.isEmpty()) {
            previousWord = shuffledWords.get(
                    shuffledWords.size() - 1
            );
        }

        shuffledWords.clear();

        for (int i = 0; i < WORDS.length; i++) {
            shuffledWords.add(i);
        }

        Collections.shuffle(shuffledWords);

        // Не повторяем последнее слово сразу
        if (previousWord != -1 &&
                shuffledWords.size() > 1 &&
                shuffledWords.get(0) == previousWord) {

            Collections.swap(shuffledWords, 0, 1);
        }

        currentPosition = 0;
    }

    // Показ английского слова
    private void showWord() {

        currentIndex = shuffledWords.get(currentPosition);

        card.animate().cancel();
        card.setRotationY(0f);

        wordText.setText(WORDS[currentIndex][0]);

        answerInput.setText("");
        answerInput.setError(null);
        feedbackText.setText("");

        answered = false;

        checkButton.setEnabled(true);
        checkButton.setAlpha(1f);

        nextButton.setEnabled(true);

        setCardColor("#14283A");
    }

    // Нормализация ответа
    private String normalizeAnswer(String answer) {

        return answer
                .trim()
                .toLowerCase(Locale.ROOT)
                .replace('ё', 'е');
    }

    // Сохранение слова в словарь
    private void saveLearnedWord(int index) {

        SharedPreferences preferences =
                getSharedPreferences(
                        "WordTrainer",
                        MODE_PRIVATE
                );

        String savedWords = preferences.getString(
                "learnedWords",
                ""
        );

        Set<String> wordSet = new LinkedHashSet<>();

        if (!savedWords.isEmpty()) {

            String[] indexes = savedWords.split(",");

            for (String item : indexes) {
                wordSet.add(item);
            }
        }

        // Добавляем слово без дубликатов
        wordSet.add(String.valueOf(index));

        StringBuilder result = new StringBuilder();

        for (String item : wordSet) {

            if (result.length() > 0) {
                result.append(",");
            }

            result.append(item);
        }

        preferences.edit()
                .putString(
                        "learnedWords",
                        result.toString()
                )
                .apply();
    }

    // Проверка ответа
    private void checkAnswer() {

        if (answered) {
            return;
        }

        String userAnswer = normalizeAnswer(
                answerInput.getText().toString()
        );

        if (userAnswer.isEmpty()) {

            answerInput.setError(
                    "Введите перевод слова"
            );

            return;
        }

        String translation = WORDS[currentIndex][1];

        String correctAnswer = normalizeAnswer(
                translation
        );

        boolean correct = userAnswer.equals(
                correctAnswer
        );

        // Сохраняем только правильный ответ
        if (correct) {
            saveLearnedWord(currentIndex);
        }

        answered = true;

        checkButton.setEnabled(false);
        checkButton.setAlpha(0.5f);

        nextButton.setEnabled(false);

        // Скрываем клавиатуру
        InputMethodManager imm =
                (InputMethodManager) getSystemService(
                        Context.INPUT_METHOD_SERVICE
                );

        if (imm != null) {

            imm.hideSoftInputFromWindow(
                    answerInput.getWindowToken(),
                    0
            );
        }

        // Проверяем настройку анимации
        SharedPreferences settings =
                getSharedPreferences(
                        "TrainerSettings",
                        MODE_PRIVATE
                );

        boolean animationEnabled =
                settings.getBoolean(
                        "animationEnabled",
                        true
                );

        // Если анимация отключена
        if (!animationEnabled) {

            showTranslation(translation, correct);

            nextButton.setEnabled(true);

            return;
        }

        // Первая половина переворота
        card.animate()
                .rotationY(90f)
                .setDuration(200)
                .withEndAction(() -> {

                    showTranslation(
                            translation,
                            correct
                    );

                    card.setRotationY(-90f);

                    // Вторая половина переворота
                    card.animate()
                            .rotationY(0f)
                            .setDuration(200)
                            .withEndAction(() -> {
                                nextButton.setEnabled(true);
                            })
                            .start();

                })
                .start();
    }

    // Показ перевода и результата
    private void showTranslation(
            String translation,
            boolean correct
    ) {

        wordText.setText(translation);

        if (correct) {

            setCardColor("#24533E");

            feedbackText.setText(
                    "✓ Правильно!"
            );

            feedbackText.setTextColor(
                    Color.rgb(100, 230, 150)
            );

        } else {

            setCardColor("#542F38");

            feedbackText.setText(
                    "✗ Неправильно"
            );

            feedbackText.setTextColor(
                    Color.rgb(255, 130, 130)
            );
        }
    }

    // Следующее слово
    private void nextWord() {

        currentPosition++;

        if (currentPosition >= shuffledWords.size()) {

            shuffleWords();

            showMessage(
                    "Новый круг! Слова перемешаны."
            );
        }

        showWord();
    }

    // Изменение цвета карточки
    private void setCardColor(String color) {

        if (card.getBackground() instanceof GradientDrawable) {

            GradientDrawable background =
                    (GradientDrawable)
                            card.getBackground().mutate();

            background.setColor(
                    Color.parseColor(color)
            );
        }
    }

    // Всплывающее сообщение
    private void showMessage(String message) {

        Toast.makeText(
                this,
                message,
                Toast.LENGTH_SHORT
        ).show();
    }
}