package king.greg.aoc2026;

import java.util.*;
import java.util.regex.MatchResult;
import java.util.regex.Pattern;

public class Day05 {

    final Set<String> buttons;

    public Day05(final String input) {
        buttons = Set.of(input.split(" "));
    }

    public long sum(final int maxPresses) {
        final Map<Long, Integer> valueMap = new HashMap<>();
        valueMap.put(0L, 0);

        final Deque<Long> values = new ArrayDeque<>();
        values.add(0L);

        while(!values.isEmpty()) {
            final var current = values.pop();
            final int presses = valueMap.get(current);
            for (final String button: buttons) {
                final Long next = press(current, button);
                if(!valueMap.containsKey(next) && next < 10000) {
                    valueMap.put(next, presses + 1);
                    if (maxPresses == -1 || presses + 1 < maxPresses) {
                        values.add(next);
                    }
                }
            }
        }

        return valueMap.keySet().stream().mapToLong(Long::longValue).sum();
    }

    private Long press(final Long value, final String button) {
        final List<Long> buttonValues = Pattern.compile("\\d+").matcher(button).results().map(MatchResult::group).map(Long::parseLong).toList();
        if (button.contains("oct")) {
            return Long.parseLong(Long.toOctalString(value));
        }else if (button.contains("bksp")){
            return value / 10;
        }else if (button.contains("->")){
            return Long.parseLong(Long.toString(value).replaceAll(Long.toString(buttonValues.get(0)), Long.toString(buttonValues.get(1))));
        }else if (button.contains("/")){
            return value / buttonValues.getFirst();
        }else if (button.contains("*")){
            return value * buttonValues.getFirst();
        }
        return Long.parseLong(value + Long.toString(buttonValues.getFirst()));
    }


}
