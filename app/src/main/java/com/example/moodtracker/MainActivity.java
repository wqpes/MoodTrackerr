package com.example.moodtracker;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import java.time.LocalDate;

public class MainActivity extends AppCompatActivity {

    private MoodRepository repository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        repository = new MoodRepository(this);

        findViewById(R.id.btnGreat).setOnClickListener(v -> openResult(MoodType.GREAT));
        findViewById(R.id.btnGood).setOnClickListener(v -> openResult(MoodType.GOOD));
        findViewById(R.id.btnNeutral).setOnClickListener(v -> openResult(MoodType.NEUTRAL));
        findViewById(R.id.btnSad).setOnClickListener(v -> openResult(MoodType.SAD));
        findViewById(R.id.btnAngry).setOnClickListener(v -> openResult(MoodType.ANGRY));
        findViewById(R.id.btnCool).setOnClickListener(v -> openResult(MoodType.COOL));

        findViewById(R.id.btnCalendar).setOnClickListener(v ->
                startActivity(new Intent(this, CalendarActivity.class)));

        findViewById(R.id.btnAbout).setOnClickListener(v ->
                startActivity(new Intent(this, AboutActivity.class)));
    }

    private void openResult(MoodType mood) {
        // Сохраняем настроение на сегодня
        String today = LocalDate.now().toString();
        DayMood day = repository.get(today);
        day.setMood(mood.name());
        repository.save(day);

        Intent intent = new Intent(this, MoodResultActivity.class);
        intent.putExtra("mood", mood.name());
        startActivity(intent);
    }
}