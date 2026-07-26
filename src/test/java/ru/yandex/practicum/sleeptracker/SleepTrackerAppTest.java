package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.sleeptracker.analysis.ChronotypeFunction;
import ru.yandex.practicum.sleeptracker.analysis.SessionCountFunction;
import ru.yandex.practicum.sleeptracker.analysis.SleeplessNightsFunction;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class SleepTrackerAppTest {

    private List<SleepingSession> loadSampleLog() throws Exception {
        try (InputStream in = getClass().getResourceAsStream("/sleep_log.txt")) {
            assertNotNull(in, "Файл-пример sleep_log.txt должен быть на classpath");
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8))) {
                return SleepLogReader.parse(reader.lines());
            }
        }
    }

    @Test
    void readsAllSessionsFromSampleLog() throws Exception {
        assertEquals(13, new SessionCountFunction().apply(loadSampleLog()).getValue());
    }

    @Test
    void countsSleeplessNightsOnSampleLog() throws Exception {
        assertEquals(20L, new SleeplessNightsFunction().apply(loadSampleLog()).getValue());
    }

    @Test
    void detectsPigeonChronotypeOnSampleLog() throws Exception {
        assertEquals(Chronotype.PIGEON, new ChronotypeFunction().apply(loadSampleLog()).getValue());
    }
}
