package ru.yandex.practicum.sleeptracker.analysis;

import ru.yandex.practicum.sleeptracker.Chronotype;
import ru.yandex.practicum.sleeptracker.SleepAnalysisFunction;
import ru.yandex.practicum.sleeptracker.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.SleepingSession;

import java.time.LocalTime;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class ChronotypeFunction implements SleepAnalysisFunction {

    private static final LocalTime OWL_BEDTIME = LocalTime.of(23, 0);
    private static final LocalTime OWL_WAKE = LocalTime.of(9, 0);
    private static final LocalTime LARK_BEDTIME = LocalTime.of(22, 0);
    private static final LocalTime LARK_WAKE = LocalTime.of(7, 0);

    @Override
    public SleepAnalysisResult apply(List<SleepingSession> sessions) {
        Map<Chronotype, Long> counts = sessions.stream()
                .filter(SleepingSession::isNightSleep)
                .map(this::classify)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        return new SleepAnalysisResult("Хронотип пользователя", dominant(counts));
    }

    private Chronotype classify(SleepingSession session) {
        LocalTime bedtime = session.getStart().toLocalTime();
        LocalTime wakeTime = session.getEnd().toLocalTime();

        if (bedtime.isAfter(OWL_BEDTIME) && wakeTime.isAfter(OWL_WAKE)) {
            return Chronotype.OWL;
        }
        if (bedtime.isBefore(LARK_BEDTIME) && wakeTime.isBefore(LARK_WAKE)) {
            return Chronotype.LARK;
        }
        return Chronotype.PIGEON;
    }

    private Chronotype dominant(Map<Chronotype, Long> counts) {
        long owl = counts.getOrDefault(Chronotype.OWL, 0L);
        long lark = counts.getOrDefault(Chronotype.LARK, 0L);
        long pigeon = counts.getOrDefault(Chronotype.PIGEON, 0L);

        if (owl > lark && owl > pigeon) {
            return Chronotype.OWL;
        }
        if (lark > owl && lark > pigeon) {
            return Chronotype.LARK;
        }
        return Chronotype.PIGEON;
    }
}
