package ru.yandex.practicum.sleeptracker.analysis;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.sleeptracker.SleepingSession;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static ru.yandex.practicum.sleeptracker.SleepQuality.GOOD;
import static ru.yandex.practicum.sleeptracker.SleepQuality.NORMAL;
import static ru.yandex.practicum.sleeptracker.analysis.TestSessions.session;

class AverageSessionDurationFunctionTest {

    private final AverageSessionDurationFunction function = new AverageSessionDurationFunction();

    @Test
    void computesAverageDuration() {
        List<SleepingSession> sessions = List.of(
                session("2025-10-01T23:00", "2025-10-02T07:00", GOOD),
                session("2025-10-02T22:00", "2025-10-03T05:30", NORMAL),
                session("2025-10-03T13:00", "2025-10-03T13:45", NORMAL)
        );

        assertEquals(325.0, ((Number) function.apply(sessions).getValue()).doubleValue());
    }

    @Test
    void roundsAverageToTwoDecimals() {
        List<SleepingSession> sessions = List.of(
                session("2025-10-01T23:00", "2025-10-02T07:00", GOOD),
                session("2025-10-02T23:00", "2025-10-03T05:01", NORMAL)
        );

        assertEquals(420.5, ((Number) function.apply(sessions).getValue()).doubleValue());
    }
}
