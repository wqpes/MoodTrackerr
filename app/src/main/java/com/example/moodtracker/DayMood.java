package com.example.moodtracker;

public class DayMood {
    private String date;
    private String mood;
    private String note;

    public DayMood() {}

    public DayMood(String date, String mood, String note) {
        this.date = date;
        this.mood = mood;
        this.note = note;
    }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getMood() { return mood; }
    public void setMood(String mood) { this.mood = mood; }

    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }
}