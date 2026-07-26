package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.sleeptracker.analysis.ChronotypeFunction;
import ru.yandex.practicum.sleeptracker.analysis.SessionCountFunction;
import ru.yandex.practicum.sleeptracker.analysis.SleeplessNightsFunction;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SleepTrackerAppTest {

    private static final List<String> SAMPLE_LOG = List.of(
            "01.10.25 23:15;02.10.25 07:30;GOOD",
            "02.10.25 23:50;03.10.25 06:40;NORMAL",
            "03.10.25 14:10;03.10.25 15:00;NORMAL",
            "03.10.25 23:40;04.10.25 08:00;BAD",
            "05.10.25 00:10;05.10.25 06:20;GOOD",
            "05.10.25 13:30;05.10.25 14:15;NORMAL",
            "06.10.25 22:30;07.10.25 05:50;GOOD",
            "07.10.25 23:45;08.10.25 06:30;GOOD",
            "08.10.25 23:50;09.10.25 07:10;GOOD",
            "10.10.25 13:00;10.10.25 14:30;NORMAL",
            "10.10.25 23:55;11.10.25 06:10;GOOD",
            "11.10.25 23:10;12.10.25 07:00;BAD",
            "30.10.25 23:50;31.10.25 06:30;GOOD"
    );

    private List<SleepingSession> sampleSessions() {
        return SleepLogReader.parse(SAMPLE_LOG.stream());
    }

    @Test
    void readsAllSessionsFromSampleLog() {
        assertEquals(13, new SessionCountFunction().apply(sampleSessions()).getValue());
    }

    @Test
    void countsSleeplessNightsOnSampleLog() {
        assertEquals(20L, new SleeplessNightsFunction().apply(sampleSessions()).getValue());
    }

    @Test
    void detectsPigeonChronotypeOnSampleLog() {
        assertEquals(Chronotype.PIGEON, new ChronotypeFunction().apply(sampleSessions()).getValue());
    }
}
