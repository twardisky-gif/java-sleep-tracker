package ru.yandex.practicum.sleeptracker.analysis;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.sleeptracker.SleepingSession;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static ru.yandex.practicum.sleeptracker.SleepQuality.GOOD;
import static ru.yandex.practicum.sleeptracker.SleepQuality.NORMAL;
import static ru.yandex.practicum.sleeptracker.analysis.TestSessions.session;

class MinSessionDurationFunctionTest {

    private final MinSessionDurationFunction function = new MinSessionDurationFunction();

    @Test
    void findsShortestSession() {
        List<SleepingSession> sessions = List.of(
                session("2025-10-01T23:00", "2025-10-02T07:00", GOOD),
                session("2025-10-02T22:00", "2025-10-03T05:30", NORMAL),
                session("2025-10-03T13:00", "2025-10-03T13:45", NORMAL)
        );

        assertEquals(45L, function.apply(sessions).getValue());
    }

    @Test
    void returnsZeroForEmptyLog() {
        assertEquals(0L, function.apply(List.of()).getValue());
    }
}
