package com.example.moodtracker;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.kizitonwose.calendar.core.CalendarDay;
import com.kizitonwose.calendar.core.CalendarMonth;
import com.kizitonwose.calendar.core.DayPosition;
import com.kizitonwose.calendar.view.CalendarView;
import com.kizitonwose.calendar.view.MonthDayBinder;
import com.kizitonwose.calendar.view.ViewContainer;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Map;

public class CalendarActivity extends AppCompatActivity {

    private MoodRepository repository;
    private LocalDate selectedDate;
    private TextView tvSelectedDate, tvMood;
    private EditText etNote;
    private CalendarView calendarView;

    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d MMMM yyyy", new Locale("ru"));

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calendar);

        repository = new MoodRepository(this);

        calendarView = findViewById(R.id.calendarView);
        tvSelectedDate = findViewById(R.id.tvSelectedDate);
        tvMood = findViewById(R.id.tvMood);
        etNote = findViewById(R.id.etNote);

        Button btnSave = findViewById(R.id.btnSaveNote);
        Button btnClear = findViewById(R.id.btnClearDay);

        // Кнопки настроения
        findViewById(R.id.btnMoodGreat).setOnClickListener(v -> setMood(MoodType.GREAT));
        findViewById(R.id.btnMoodGood).setOnClickListener(v -> setMood(MoodType.GOOD));
        findViewById(R.id.btnMoodNeutral).setOnClickListener(v -> setMood(MoodType.NEUTRAL));
        findViewById(R.id.btnMoodCool).setOnClickListener(v -> setMood(MoodType.COOL));
        findViewById(R.id.btnMoodSad).setOnClickListener(v -> setMood(MoodType.SAD));
        findViewById(R.id.btnMoodAngry).setOnClickListener(v -> setMood(MoodType.ANGRY));

        selectedDate = LocalDate.now();
        setupCalendar();
        loadDay(selectedDate);

        btnSave.setOnClickListener(v -> {
            if (selectedDate.isAfter(LocalDate.now())) {
                Toast.makeText(this, "Нельзя писать заметки на будущее", Toast.LENGTH_SHORT).show();
                return;
            }
            DayMood day = repository.get(selectedDate.toString());
            day.setNote(etNote.getText().toString().trim());
            repository.save(day);
            Toast.makeText(this, "Заметка сохранена", Toast.LENGTH_SHORT).show();
        });

        btnClear.setOnClickListener(v -> {
            if (selectedDate.isAfter(LocalDate.now())) {
                Toast.makeText(this, "Нельзя изменять будущие дни", Toast.LENGTH_SHORT).show();
                return;
            }
            DayMood day = new DayMood(selectedDate.toString(), null, "");
            repository.save(day);
            loadDay(selectedDate);
            calendarView.notifyCalendarChanged();
            Toast.makeText(this, "День очищен", Toast.LENGTH_SHORT).show();
        });
    }

    private void setupCalendar() {
        YearMonth currentMonth = YearMonth.now();
        YearMonth startMonth = currentMonth.minusMonths(12);
        YearMonth endMonth = currentMonth.plusMonths(1);

        calendarView.setup(startMonth, endMonth, DayOfWeek.MONDAY);
        calendarView.scrollToMonth(currentMonth);

        calendarView.setDayBinder(new MonthDayBinder<DayViewContainer>() {
            @Override
            public DayViewContainer create(View view) {
                return new DayViewContainer(view);
            }

            @Override
            public void bind(DayViewContainer container, CalendarDay day) {
                container.tvDay.setText(String.valueOf(day.getDate().getDayOfMonth()));
                container.day = day;

                // Сброс
                container.dot.setVisibility(View.GONE);
                container.tvDay.setTextColor(Color.BLACK);
                container.tvDay.setBackgroundResource(0);

                if (day.getPosition() != DayPosition.MonthDate) {
                    container.tvDay.setTextColor(Color.LTGRAY);
                    return;
                }

                // Выделение выбранного дня
                if (day.getDate().equals(selectedDate)) {
                    container.tvDay.setBackgroundResource(R.drawable.selected_day_bg);
                    container.tvDay.setTextColor(Color.WHITE);
                }

                // Цветная точка
                DayMood moodDay = repository.get(day.getDate().toString());
                if (moodDay.getMood() != null) {
                    container.dot.setVisibility(View.VISIBLE);
                    int color = getMoodColor(moodDay.getMood());
                    container.dot.setBackgroundColor(color);
                }

                container.view.setOnClickListener(v -> {
                    selectedDate = day.getDate();
                    loadDay(selectedDate);
                    calendarView.notifyCalendarChanged();
                });
            }
        });
    }

    private void setMood(MoodType mood) {
        if (selectedDate.isAfter(LocalDate.now())) {
            Toast.makeText(this, "Нельзя ставить настроение на будущие дни", Toast.LENGTH_SHORT).show();
            return;
        }

        DayMood day = repository.get(selectedDate.toString());
        day.setMood(mood.name());
        repository.save(day);
        loadDay(selectedDate);
        calendarView.notifyCalendarChanged();
        Toast.makeText(this, "Настроение сохранено: " + mood.getEmoji(), Toast.LENGTH_SHORT).show();
    }

    private void loadDay(LocalDate date) {
        tvSelectedDate.setText("Дата: " + date.format(formatter));
        DayMood day = repository.get(date.toString());

        if (day.getMood() != null) {
            try {
                MoodType mood = MoodType.valueOf(day.getMood());
                tvMood.setText("Настроение: " + mood.getEmoji() + "  " + mood.getTitle());
            } catch (Exception e) {
                tvMood.setText("Настроение: не указано");
            }
        } else {
            tvMood.setText("Настроение: не указано");
        }

        etNote.setText(day.getNote() != null ? day.getNote() : "");
    }

    private int getMoodColor(String moodName) {
        try {
            MoodType mood = MoodType.valueOf(moodName);
            switch (mood) {
                case GREAT:
                case GOOD:
                    return Color.parseColor("#4CAF50"); // зелёный
                case NEUTRAL:
                    return Color.parseColor("#9E9E9E"); // серый
                case SAD:
                    return Color.parseColor("#2196F3"); // синий
                case ANGRY:
                    return Color.parseColor("#F44336"); // красный
                case COOL:
                    return Color.parseColor("#9C27B0"); // фиолетовый
                default:
                    return Color.GRAY;
            }
        } catch (Exception e) {
            return Color.GRAY;
        }
    }

    // Контейнер для дня
    class DayViewContainer extends ViewContainer {
        final TextView tvDay;
        final View dot;
        final View view;
        CalendarDay day;

        public DayViewContainer(View view) {
            super(view);
            this.view = view;
            tvDay = view.findViewById(R.id.tvDay);
            dot = view.findViewById(R.id.dot);
        }
    }
}