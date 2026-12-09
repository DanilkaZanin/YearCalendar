package org.example.util;

/**
 *  Utility класс для констант календаря
 */
public final class CalendarConstants {
    private CalendarConstants() {
        throw new AssertionError("Нельзя создать экземпляр утилитарного класса");
    }

    public static final String WEEK = "Пн Вт Ср Чт Пт Сб Вс";

    /**
     * Полные названия дней недели, начиная с понедельнка
     */
    public static final String[] DAY_NAMES = {
            "Понедельнк", "Вторник", "Среда", "Четверг", "Пятница", "Суббота", "Воскресенье"
    };

    /**
     * Возвращает полное название дня недели по его номеру (1 - понедельник)
     */
    public static String recieveDayName(int dayOfWeek) {
        if (dayOfWeek < 1 || dayOfWeek > DAY_NAMES.length) {
            throw new IllegalArgumentException("Неверный номер дня недели: " + dayOfWeek + ", ожидаеться от 1 до 7");
        }
        return DAY_NAMES[dayOfWeek - 1];
    }

    public static final String[] MONTH_NAMES = {
            "Январь", "Февраль", "Март", "Апрель", "Май", "Июнь",
            "Июль", "Август", "Сентябрь", "Октябрь", "Ноябрь", "Декабрь"
    };
}
