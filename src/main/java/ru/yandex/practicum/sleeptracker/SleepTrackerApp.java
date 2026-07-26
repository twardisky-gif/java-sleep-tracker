package ru.yandex.practicum.sleeptracker;

import ru.yandex.practicum.sleeptracker.analysis.AverageSessionDurationFunction;
import ru.yandex.practicum.sleeptracker.analysis.BadQualitySessionCountFunction;
import ru.yandex.practicum.sleeptracker.analysis.ChronotypeFunction;
import ru.yandex.practicum.sleeptracker.analysis.MaxSessionDurationFunction;
import ru.yandex.practicum.sleeptracker.analysis.MinSessionDurationFunction;
import ru.yandex.practicum.sleeptracker.analysis.SessionCountFunction;
import ru.yandex.practicum.sleeptracker.analysis.SleeplessNightsFunction;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.List;

public class SleepTrackerApp {

    private static final String DEFAULT_LOG_RESOURCE = "/sleep_log.txt";

    private final List<SleepAnalysisFunction> functions = List.of(
            new SessionCountFunction(),
            new MinSessionDurationFunction(),
            new MaxSessionDurationFunction(),
            new AverageSessionDurationFunction(),
            new BadQualitySessionCountFunction(),
            new SleeplessNightsFunction(),
            new ChronotypeFunction()
    );

    public static void main(String[] args) throws IOException {
        List<SleepingSession> sessions = loadSessions(args);

        SleepTrackerApp app = new SleepTrackerApp();
        app.functions.forEach(function -> {
            SleepAnalysisResult result = function.apply(sessions);
            System.out.println(result);
        });
    }

    private static List<SleepingSession> loadSessions(String[] args) throws IOException {
        if (args.length > 0) {
            return SleepLogReader.read(Path.of(args[0]));
        }
        return loadBundledSample();
    }

    private static List<SleepingSession> loadBundledSample() throws IOException {
        try (InputStream in = SleepTrackerApp.class.getResourceAsStream(DEFAULT_LOG_RESOURCE)) {
            if (in == null) {
                throw new IOException(
                        "Не найден лог сна. Укажите путь к файлу аргументом командной строки.");
            }
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8))) {
                return SleepLogReader.parse(reader.lines());
            }
        }
    }
}
