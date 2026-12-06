package com.example.moodtracker;

public enum MoodType {
    GREAT("Отлично!", "😊"),
    GOOD("Хорошо", "🙂"),
    NEUTRAL("Нормально", "😐"),
    SAD("Не грусти", "😢"),
    ANGRY("Ты справишься!", "😠"),
    COOL("Круто!", "😎");

    private final String title;
    private final String emoji;

    MoodType(String title, String emoji) {
        this.title = title;
        this.emoji = emoji;
    }

    public String getTitle() {
        return title;
    }

    public String getEmoji() {
        return emoji;
    }
}