package king.greg.aoc2026;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public record Day01(List<String> lines) {

    public long common(final boolean least) {
        final Map<Integer, Integer> counts = new HashMap<>();
        for (final String line : lines) {
            final var key = Integer.parseInt(line);
            counts.put(key, counts.getOrDefault(key, 0) + 1);
        }
        return counts.entrySet().stream()
                .sorted(Map.Entry.comparingByValue(least ? Comparator.<Integer>naturalOrder() : Comparator.<Integer>reverseOrder()))
                .limit(3)
                .map(Map.Entry::getKey)
                .reduce(1, (a, b) -> a * b);
    }
}
