package ru.arkhipov.MyThirdTestApp.util;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TimeDifferenceUtil {
    public static String calculateTimeDifference(String startTimeString) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        LocalDateTime startTime = LocalDateTime.parse(startTimeString, formatter);
        LocalDateTime currentTime = LocalDateTime.now();

        return formatDuration(Duration.between(startTime, currentTime));
    }

    private static String formatDuration(Duration duration) {
        long days = duration.toDays();
        long hours = duration.toHours() % 24;
        long minutes = duration.toMinutes() % 60;
        long seconds = duration.getSeconds() % 60;
        long millis = duration.toMillis() % 1000;

        if (days > 0) {
            return String.format("Для отправки запроса потребовалось: %d д %d ч %d мин", days, hours, minutes);
        } else if (hours > 0) {
            return String.format("Для отправки запроса потребовалось: %d ч %d мин %d сек", hours, minutes, seconds);
        } else if (minutes > 0) {
            return String.format("Для отправки запроса потребовалось: %d мин %d сек", minutes, seconds);
        } else if (seconds > 0) {
            return String.format("Для отправки запроса потребовалось: %d сек %d мс", seconds, millis);
        } else {
            return String.format("Для отправки запроса потребовалось: %d мс", millis);
        }
    }
}
