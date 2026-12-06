package com.example.moodtracker;

public class MoodMessages {
    public static class Message {
        public final String title;
        public final String text;

        public Message(String title, String text) {
            this.title = title;
            this.text = text;
        }
    }

    public static Message get(MoodType mood) {
        switch (mood) {
            case GREAT:
                return new Message("Отлично!", "Улыбка — лучшее лекарство.");
            case GOOD:
                return new Message("Хорошо!", "Продолжай в том же духе!");
            case NEUTRAL:
                return new Message("Нормально", "Сегодня обычный день — и это тоже хорошо.");
            case SAD:
                return new Message("Не грусти", "После дождя всегда появляется радуга.");
            case ANGRY:
                return new Message("Ты справишься!", "Даже сложный день когда-нибудь закончится.");
            case COOL:
                return new Message("Круто!", "Ты сегодня на волне 😎");
            default:
                return new Message("", "");
        }
    }
}