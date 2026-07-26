package ru.yandex.practicum.sleeptracker.analysis;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.sleeptracker.SleepingSession;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static ru.yandex.practicum.sleeptracker.SleepQuality.GOOD;
import static ru.yandex.practicum.sleeptracker.SleepQuality.NORMAL;
import static ru.yandex.practicum.sleeptracker.analysis.TestSessions.session;

class SessionCountFunctionTest {

    private final SessionCountFunction function = new SessionCountFunction();

    @Test
    void countsAllSessions() {
        List<SleepingSession> sessions = List.of(
                session("2025-10-01T23:00", "2025-10-02T07:00", GOOD),
                session("2025-10-02T14:00", "2025-10-02T15:00", NORMAL),
                session("2025-10-02T23:00", "2025-10-03T07:00", GOOD)
        );

        assertEquals(3, function.apply(sessions).getValue());
    }

    @Test
    void returnsZeroForEmptyLog() {
        assertEquals(0, function.apply(List.of()).getValue());
    }
}
