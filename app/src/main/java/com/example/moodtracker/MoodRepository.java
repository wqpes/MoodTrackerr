package com.example.moodtracker;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;

public class MoodRepository {
    private static final String PREFS = "mood_tracker";
    private static final String KEY = "days";
    private final SharedPreferences prefs;
    private final Gson gson = new Gson();

    public MoodRepository(Context context) {
        prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    public Map<String, DayMood> getAll() {
        String json = prefs.getString(KEY, null);
        if (json == null) return new HashMap<>();
        Type type = new TypeToken<Map<String, DayMood>>(){}.getType();
        Map<String, DayMood> map = gson.fromJson(json, type);
        return map != null ? map : new HashMap<>();
    }

    public DayMood get(String date) {
        Map<String, DayMood> all = getAll();
        DayMood day = all.get(date);
        if (day == null) {
            day = new DayMood(date, null, "");
        }
        return day;
    }

    public void save(DayMood day) {
        Map<String, DayMood> all = getAll();
        all.put(day.getDate(), day);
        prefs.edit().putString(KEY, gson.toJson(all)).apply();
    }
}