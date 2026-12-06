package com.example.moodtracker;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MoodResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mood_result);

        String moodName = getIntent().getStringExtra("mood");
        MoodType mood = MoodType.valueOf(moodName);

        LinearLayout root = findViewById(R.id.rootLayout);
        TextView tvEmoji = findViewById(R.id.tvEmoji);
        TextView tvTitle = findViewById(R.id.tvTitle);
        TextView tvMessage = findViewById(R.id.tvMessage);
        Button btnChange = findViewById(R.id.btnChange);

        switch (mood) {
            case GREAT:
            case GOOD:
                root.setBackgroundColor(Color.parseColor("#FFF9C4"));
                break;
            case SAD:
                root.setBackgroundColor(Color.parseColor("#BBDEFB"));
                break;
            case ANGRY:
                root.setBackgroundColor(Color.parseColor("#FFCDD2"));
                break;
            case COOL:
                root.setBackgroundColor(Color.parseColor("#E1BEE7"));
                break;
            default:
                root.setBackgroundColor(Color.parseColor("#F5F5F5"));
        }

        MoodMessages.Message msg = MoodMessages.get(mood);
        tvEmoji.setText(mood.getEmoji());
        tvTitle.setText(msg.title);
        tvMessage.setText(msg.text);

        btnChange.setOnClickListener(v -> finish());
    }
}