package ru.yandex.practicum.sleeptracker.analysis;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.sleeptracker.SleepingSession;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static ru.yandex.practicum.sleeptracker.SleepQuality.BAD;
import static ru.yandex.practicum.sleeptracker.SleepQuality.GOOD;
import static ru.yandex.practicum.sleeptracker.SleepQuality.NORMAL;
import static ru.yandex.practicum.sleeptracker.analysis.TestSessions.session;

class BadQualitySessionCountFunctionTest {

    private final BadQualitySessionCountFunction function = new BadQualitySessionCountFunction();

    @Test
    void countsOnlyBadSessions() {
        List<SleepingSession> sessions = List.of(
                session("2025-10-01T23:00", "2025-10-02T07:00", GOOD),
                session("2025-10-02T23:00", "2025-10-03T05:00", BAD),
                session("2025-10-03T23:00", "2025-10-04T06:00", NORMAL),
                session("2025-10-04T23:00", "2025-10-05T04:00", BAD)
        );

        assertEquals(2L, function.apply(sessions).getValue());
    }

    @Test
    void returnsZeroWhenNoBadSessions() {
        List<SleepingSession> sessions = List.of(
                session("2025-10-01T23:00", "2025-10-02T07:00", GOOD),
                session("2025-10-02T23:00", "2025-10-03T06:00", NORMAL)
        );

        assertEquals(0L, function.apply(sessions).getValue());
    }
}
