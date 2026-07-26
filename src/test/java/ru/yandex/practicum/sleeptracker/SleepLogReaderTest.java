package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SleepLogReaderTest {

    @Test
    void parsesLineIntoSession() {
        SleepingSession session = SleepLogReader.parseLine("01.10.25 22:15;02.10.25 08:00;GOOD");

        assertEquals(LocalDateTime.of(2025, 10, 1, 22, 15), session.getStart());
        assertEquals(LocalDateTime.of(2025, 10, 2, 8, 0), session.getEnd());
        assertEquals(SleepQuality.GOOD, session.getQuality());
        assertEquals(585L, session.getDurationMinutes());
    }

    @Test
    void trimsWhitespaceAroundQuality() {
        SleepingSession session = SleepLogReader.parseLine("03.10.25 23:30;04.10.25 06:20;BAD ");

        assertEquals(SleepQuality.BAD, session.getQuality());
    }
}
