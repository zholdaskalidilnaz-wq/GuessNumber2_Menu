package com.example.guessnumber2;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    TextView tvInfo;
    EditText etInput;
    Button btnCheck;

    int guess;
    boolean gameFinished = false;
    int attempts = 0;

    int maxNumber = 100; // current difficulty

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Находим наш Тулбар
        androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbar);

        // 2. Назначаем его в качестве ActionBar для нашего меню
        setSupportActionBar(toolbar);

        // Дальше идет ваш старый код...
        tvInfo = findViewById(R.id.tvInfo);
        etInput = findViewById(R.id.etInput);
        btnCheck = findViewById(R.id.btnCheck);

        startNewGame();
        // ... и так далее
        tvInfo = findViewById(R.id.tvInfo);
        etInput = findViewById(R.id.etInput);
        btnCheck = findViewById(R.id.btnCheck);

        startNewGame();

        btnCheck.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!gameFinished) {
                    String text = etInput.getText().toString().trim();

                    if (text.isEmpty()) {
                        tvInfo.setText("Введите число");
                        return;
                    }

                    attempts++;
                    int input = Integer.parseInt(text);

                    if (input > guess) {
                        tvInfo.setText("Слишком много");
                    } else if (input < guess) {
                        tvInfo.setText("Слишком мало");
                    } else {
                        tvInfo.setText("Дұрыс таптың! " + attempts + " әрекет");
                        btnCheck.setText("Играть снова");
                        gameFinished = true;
                    }
                } else {
                    startNewGame();
                }

                etInput.setText("");
            }
        });
    }

    private void startNewGame() {
        guess = (int) (Math.random() * (maxNumber + 1));
        attempts = 0;
        gameFinished = false;
        btnCheck.setText("Проверить");
        tvInfo.setText("Попробуй угадать число от 0 до " + maxNumber);
        etInput.setText("");
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.game_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.menu_new_game) {
            startNewGame();
            Toast.makeText(this, "Новая игра", Toast.LENGTH_SHORT).show();
            return true;
        }

        if (id == R.id.menu_easy) {
            maxNumber = 50;
            startNewGame();
            Toast.makeText(this, "Easy mode: 0-50", Toast.LENGTH_SHORT).show();
            return true;
        }

        if (id == R.id.menu_medium) {
            maxNumber = 100;
            startNewGame();
            Toast.makeText(this, "Medium mode: 0-100", Toast.LENGTH_SHORT).show();
            return true;
        }

        if (id == R.id.menu_hard) {
            maxNumber = 200;
            startNewGame();
            Toast.makeText(this, "Hard mode: 0-200", Toast.LENGTH_SHORT).show();
            return true;
        }

        if (id == R.id.menu_stats) {
            Toast.makeText(this, "Attempts: " + attempts, Toast.LENGTH_SHORT).show();
            return true;
        }

        if (id == R.id.menu_help) {
            tvInfo.setText("Введите число и нажмите Проверить");
            return true;
        }

        if (id == R.id.menu_about) {
            tvInfo.setText("Игра Угадай число с меню");
            return true;
        }

        if (id == R.id.menu_exit) {
            finish();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}