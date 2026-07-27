package ru.yandex.practicum.sleeptracker.analysis;

import ru.yandex.practicum.sleeptracker.SleepAnalysisFunction;
import ru.yandex.practicum.sleeptracker.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.SleepingSession;

import java.util.List;

public class AverageSessionDurationFunction implements SleepAnalysisFunction {

    private static final double NO_SESSIONS_AVERAGE = 0.0;
    private static final double ROUNDING_SCALE = 100.0;

    @Override
    public SleepAnalysisResult apply(List<SleepingSession> sessions) {
        double average = sessions.stream()
                .mapToLong(SleepingSession::getDurationMinutes)
                .average()
                .orElse(NO_SESSIONS_AVERAGE);
        double rounded = Math.round(average * ROUNDING_SCALE) / ROUNDING_SCALE;
        return new SleepAnalysisResult("Средняя продолжительность сессии (мин)", rounded);
    }
}
