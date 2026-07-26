package ru.yandex.practicum.sleeptracker;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public final class SleepLogReader {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yy HH:mm");
    private static final String FIELD_SEPARATOR = ";";

    private SleepLogReader() {
    }

    public static List<SleepingSession> read(Path path) throws IOException {
        return parse(Files.readAllLines(path, StandardCharsets.UTF_8).stream());
    }

    public static List<SleepingSession> parse(Stream<String> lines) {
        return lines
                .map(String::trim)
                .filter(line -> !line.isEmpty())
                .map(SleepLogReader::parseLine)
                .collect(Collectors.toList());
    }

    static SleepingSession parseLine(String line) {
        String[] parts = line.split(FIELD_SEPARATOR);
        LocalDateTime start = LocalDateTime.parse(parts[0].trim(), FORMATTER);
        LocalDateTime end = LocalDateTime.parse(parts[1].trim(), FORMATTER);
        SleepQuality quality = SleepQuality.valueOf(parts[2].trim());
        return new SleepingSession(start, end, quality);
    }
}
