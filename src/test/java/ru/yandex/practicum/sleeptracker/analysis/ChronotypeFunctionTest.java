package ru.yandex.practicum.sleeptracker.analysis;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.sleeptracker.Chronotype;
import ru.yandex.practicum.sleeptracker.SleepingSession;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static ru.yandex.practicum.sleeptracker.SleepQuality.GOOD;
import static ru.yandex.practicum.sleeptracker.SleepQuality.NORMAL;
import static ru.yandex.practicum.sleeptracker.analysis.TestSessions.session;

class ChronotypeFunctionTest {

    private final ChronotypeFunction function = new ChronotypeFunction();

    @Test
    void detectsOwlWhenLateNightsDominate() {
        List<SleepingSession> sessions = List.of(
                session("2025-10-01T23:30", "2025-10-02T09:30", GOOD),
                session("2025-10-02T23:40", "2025-10-03T09:20", GOOD),
                session("2025-10-03T23:20", "2025-10-04T10:00", NORMAL),
                session("2025-10-04T22:30", "2025-10-05T06:30", NORMAL)
        );

        assertEquals(Chronotype.OWL, function.apply(sessions).getValue());
    }

    @Test
    void detectsLarkWhenEarlyNightsDominate() {
        List<SleepingSession> sessions = List.of(
                session("2025-10-01T21:00", "2025-10-02T06:00", GOOD),
                session("2025-10-02T21:30", "2025-10-03T06:30", GOOD),
                session("2025-10-03T20:45", "2025-10-04T05:50", NORMAL)
        );

        assertEquals(Chronotype.LARK, function.apply(sessions).getValue());
    }

    @Test
    void returnsPigeonWhenOwlAndLarkAreTied() {
        List<SleepingSession> sessions = List.of(
                session("2025-10-01T23:30", "2025-10-02T09:30", GOOD),
                session("2025-10-02T21:00", "2025-10-03T06:00", GOOD)
        );

        assertEquals(Chronotype.PIGEON, function.apply(sessions).getValue());
    }

    @Test
    void ignoresDaytimeNaps() {
        List<SleepingSession> sessions = List.of(
                session("2025-10-01T21:00", "2025-10-02T06:00", GOOD),
                session("2025-10-02T13:00", "2025-10-02T14:30", NORMAL),
                session("2025-10-03T13:00", "2025-10-03T14:00", NORMAL)
        );

        assertEquals(Chronotype.LARK, function.apply(sessions).getValue());
    }
}
