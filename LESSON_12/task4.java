package org.example;

import java.util.Comparator;

class Main {

    public static void main(String[] args) {
        DateTime today = new DateTime(17, 11, 2026, 10, 0, 0);
        DateTime timeOfRent = new DateTime(10, 11, 2026, 12, 0, 0);
        DateTime timeOfReturn = new DateTime(20, 11, 2026, 12, 0, 0);

        RentedFilm film1 = new RentedFilm("Интерстеллар", timeOfRent, timeOfReturn);

        DateTimeComparator comparator = new DateTimeComparator();
        boolean overdue = comparator.compare(today, film1.getTimeOfReturn()) > 0;

        System.out.println("Фильм \"" + film1.getTimeOfReturn().day + "."
                + film1.getTimeOfReturn().month + "."
                + film1.getTimeOfReturn().year + "\" — просрочен: " + overdue);
    }
}

class DateTimeComparator implements Comparator<DateTime> {

    @Override
    public int compare(DateTime o1, DateTime o2) {
        int result = Integer.compare(o1.year, o2.year);
        if (result != 0) {
            return result;
        }
        result = Integer.compare(o1.month, o2.month);
        if (result != 0) {
            return result;
        }
        result = Integer.compare(o1.day, o2.day);
        if (result != 0) {
            return result;
        }
        result = Integer.compare(o1.hours, o2.hours);
        if (result != 0) {
            return result;
        }
        result = Integer.compare(o1.minutes, o2.minutes);
        if (result != 0) {
            return result;
        }
        return Integer.compare(o1.seconds, o2.seconds);
    }
}
class RentedFilm {

    private String name;
    private DateTime timeOfRent;
    private DateTime timeOfReturn;

    public RentedFilm(String name, DateTime timeOfRent, DateTime timeOfReturn) {
        this.name = name;
        this.timeOfRent = timeOfRent;
        this.timeOfReturn = timeOfReturn;
    }

    public DateTime getTimeOfRent() {
        return timeOfRent;
    }

    public DateTime getTimeOfReturn() {
        return timeOfReturn;
    }
}

class DateTime {

    public int day;
    public int month;
    public int year;
    public int hours;
    public int minutes;
    public int seconds;

    public DateTime(int day, int month, int year, int hours, int minutes, int seconds) {
        this.day = day;
        this.month = month;
        this.year = year;
        this.hours = hours;
        this.minutes = minutes;
        this.seconds = seconds;
    }
}