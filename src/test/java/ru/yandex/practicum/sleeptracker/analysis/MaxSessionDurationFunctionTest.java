package ru.yandex.practicum.sleeptracker.analysis;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.sleeptracker.SleepingSession;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static ru.yandex.practicum.sleeptracker.SleepQuality.GOOD;
import static ru.yandex.practicum.sleeptracker.SleepQuality.NORMAL;
import static ru.yandex.practicum.sleeptracker.analysis.TestSessions.session;

class MaxSessionDurationFunctionTest {

    private final MaxSessionDurationFunction function = new MaxSessionDurationFunction();

    @Test
    void findsLongestSession() {
        List<SleepingSession> sessions = List.of(
                session("2025-10-01T23:00", "2025-10-02T07:00", GOOD),
                session("2025-10-02T22:00", "2025-10-03T05:30", NORMAL),
                session("2025-10-03T13:00", "2025-10-03T13:45", NORMAL)
        );

        assertEquals(480L, function.apply(sessions).getValue());
    }

    @Test
    void handlesSingleSession() {
        List<SleepingSession> sessions = List.of(
                session("2025-10-01T23:00", "2025-10-02T06:00", GOOD)
        );

        assertEquals(420L, function.apply(sessions).getValue());
    }
}
