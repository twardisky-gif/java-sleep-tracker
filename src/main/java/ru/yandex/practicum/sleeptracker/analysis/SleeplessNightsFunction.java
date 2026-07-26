package ru.yandex.practicum.sleeptracker.analysis;

import ru.yandex.practicum.sleeptracker.SleepAnalysisFunction;
import ru.yandex.practicum.sleeptracker.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.SleepingSession;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;

public class SleeplessNightsFunction implements SleepAnalysisFunction {

    @Override
    public SleepAnalysisResult apply(List<SleepingSession> sessions) {
        return new SleepAnalysisResult("Бессонных ночей", countSleeplessNights(sessions));
    }

    private long countSleeplessNights(List<SleepingSession> sessions) {
        if (sessions.isEmpty()) {
            return 0;
        }

        long nightsWithSleep = sessions.stream()
                .map(SleepingSession::nightDate)
                .flatMap(Optional::stream)
                .distinct()
                .count();

        return Math.max(0, countTotalNights(sessions) - nightsWithSleep);
    }

    private long countTotalNights(List<SleepingSession> sessions) {
        LocalDateTime firstStart = sessions.get(0).getStart();
        LocalDateTime lastEnd = sessions.get(sessions.size() - 1).getEnd();

        LocalDate firstNight = firstStart.toLocalTime().isBefore(LocalTime.NOON)
                ? firstStart.toLocalDate()
                : firstStart.toLocalDate().plusDays(1);
        LocalDate lastNight = lastEnd.toLocalDate();

        long nights = ChronoUnit.DAYS.between(firstNight, lastNight) + 1;
        return Math.max(0, nights);
    }
}
