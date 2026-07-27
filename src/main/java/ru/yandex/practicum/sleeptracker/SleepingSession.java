package ru.yandex.practicum.sleeptracker;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Objects;
import java.util.Optional;

public class SleepingSession {

    private static final LocalTime NIGHT_END = LocalTime.of(6, 0);

    private final LocalDateTime start;
    private final LocalDateTime end;
    private final SleepQuality quality;

    public SleepingSession(LocalDateTime start, LocalDateTime end, SleepQuality quality) {
        this.start = start;
        this.end = end;
        this.quality = quality;
    }

    public LocalDateTime getStart() {
        return start;
    }

    public LocalDateTime getEnd() {
        return end;
    }

    public SleepQuality getQuality() {
        return quality;
    }

    public long getDurationMinutes() {
        return Duration.between(start, end).toMinutes();
    }

    public Optional<LocalDate> nightDate() {
        boolean crossesMidnight = !start.toLocalDate().equals(end.toLocalDate());
        if (crossesMidnight) {
            return Optional.of(start.toLocalDate().plusDays(1));
        }
        if (start.toLocalTime().isBefore(NIGHT_END)) {
            return Optional.of(start.toLocalDate());
        }
        return Optional.empty();
    }

    public boolean isNightSleep() {
        return nightDate().isPresent();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        SleepingSession that = (SleepingSession) o;
        return Objects.equals(start, that.start)
                && Objects.equals(end, that.end)
                && quality == that.quality;
    }

    @Override
    public int hashCode() {
        return Objects.hash(start, end, quality);
    }

    @Override
    public String toString() {
        return "SleepingSession{" + start + " - " + end + ", " + quality + '}';
    }
}
