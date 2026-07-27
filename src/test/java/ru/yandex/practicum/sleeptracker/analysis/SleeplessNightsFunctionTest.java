package ru.yandex.practicum.sleeptracker.analysis;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.sleeptracker.SleepingSession;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static ru.yandex.practicum.sleeptracker.SleepQuality.GOOD;
import static ru.yandex.practicum.sleeptracker.SleepQuality.NORMAL;
import static ru.yandex.practicum.sleeptracker.analysis.TestSessions.session;

class SleeplessNightsFunctionTest {

    private final SleeplessNightsFunction function = new SleeplessNightsFunction();

    @Test
    void noSleeplessNightsWhenEveryNightHasSleep() {
        List<SleepingSession> sessions = List.of(
                session("2025-10-01T23:00", "2025-10-02T07:00", GOOD),
                session("2025-10-02T23:00", "2025-10-03T07:00", NORMAL)
        );

        assertEquals(0L, function.apply(sessions).getValue());
    }

    @Test
    void countsNightWithoutSleepInTheMiddle() {
        List<SleepingSession> sessions = List.of(
                session("2025-10-01T23:00", "2025-10-02T07:00", GOOD),
                session("2025-10-03T23:00", "2025-10-04T07:00", NORMAL)
        );

        assertEquals(1L, function.apply(sessions).getValue());
    }

    @Test
    void worksAcrossMonthBoundary() {
        List<SleepingSession> sessions = List.of(
                session("2025-10-31T23:00", "2025-11-01T07:00", GOOD),
                session("2025-11-02T23:00", "2025-11-03T07:00", NORMAL)
        );

        assertEquals(1L, function.apply(sessions).getValue());
    }

    @Test
    void daytimeOnlySleepCountsAsSleeplessNight() {
        List<SleepingSession> sessions = List.of(
                session("2025-10-01T09:00", "2025-10-01T11:00", GOOD),
                session("2025-10-01T14:00", "2025-10-01T15:00", NORMAL)
        );

        assertEquals(1L, function.apply(sessions).getValue());
    }

    @Test
    void earlyMorningSleepIsNotSleepless() {
        List<SleepingSession> sessions = List.of(
                session("2025-10-01T02:00", "2025-10-01T05:00", GOOD)
        );

        assertEquals(0L, function.apply(sessions).getValue());
    }

    @Test
    void emptyLogHasNoSleeplessNights() {
        assertEquals(0L, function.apply(List.of()).getValue());
    }
}
