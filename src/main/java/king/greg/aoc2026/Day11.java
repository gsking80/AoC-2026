package king.greg.aoc2026;

import org.apache.commons.lang3.tuple.Pair;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Day11 {

    final List<String> instructions;

    public Day11(final List<String> lines) {
        instructions = lines;
    }

    public long location(final long initialValue) {
        long value = initialValue;
        for (final String instruction: instructions) {
            final var parts = instruction.split(" ");
            boolean shouldRun = true;
            if (parts.length > 5) {
                switch(parts[7]) {
                    case("<") -> shouldRun = value < Long.parseLong(parts[8]);
                    case(">") -> shouldRun = value > Long.parseLong(parts[8]);
                }
            }
            if (shouldRun) {
                switch(parts[3]) {
                    case("+") -> value += Long.parseLong(parts[4]);
                    case("-") -> value = Long.parseLong(parts[2]) - value;
                }
            }
        }
        return value;
    }

    public long possibleLocations(final long item) {
        List<Pair<Long,Long>> ranges = List.of(Pair.of(item, item));
        for (int i = instructions.size() - 1; i >= 0; i--) {
            final var parts = instructions.get(i).split(" ");
            List<Pair<Long,Long>> previousRanges = new ArrayList<>();
            for (final var range : ranges) {
                final boolean addition = "+".equals(parts[3]);
                long targetLeft = range.getLeft();
                long targetRight = range.getRight();
                // Reverse order on subtraction
                long originalLeft = addition ? (targetLeft - Long.parseLong(parts[4])) : (Long.parseLong(parts[2]) - targetRight);
                long originalRight = addition ? (targetRight - Long.parseLong(parts[4])) : (Long.parseLong(parts[2]) - targetLeft);
                if (parts.length > 5) {
                    final long decisionValue = Long.parseLong(parts[8]);
                    switch (parts[7]) {
                        case("<") -> {
                            // target = modified original if original < B
                            // EITHER
                            // target = original where original >= B
                            // Add the previous ranges that would not have changed
                            if (targetLeft >= decisionValue) { // all target values passed through unchanged
                                previousRanges.add(range);
                            } else if (targetRight >= decisionValue) {// some target values passed through
                                previousRanges.add(Pair.of(decisionValue, targetRight));
                            }
                            // Add the original values that would have changed, reversing order on subtraction
                            // target = modified original BUT ONLY IF original < B
                            if (originalRight < decisionValue) { // Add the whole range
                                previousRanges.add(Pair.of(originalLeft, originalRight));
                            } else if (originalLeft < decisionValue) { // Some values in this range would change
                                previousRanges.add(Pair.of(originalLeft, decisionValue - 1));
                            }
                        }
                        case(">") -> {
                            // target = modified original if original > B
                            // EITHER
                            // target = original where original <= B
                            // Add the previous ranges that would not have changed
                            if (targetRight <= decisionValue) { // all target values passed through unchanged
                                previousRanges.add(range);
                            } else if (targetLeft <= decisionValue) {// some target values passed through
                                previousRanges.add(Pair.of(targetLeft, decisionValue));
                            }
                            // Add the original values that would have changed, reversing order on subtraction
                            // target = modified original BUT ONLY IF original > B
                            if (originalLeft > decisionValue) { // Add the whole range
                                previousRanges.add(Pair.of(originalLeft, originalRight));
                            } else if (originalRight > decisionValue) { // Some values in this range would change
                                previousRanges.add(Pair.of(decisionValue + 1, originalRight));
                            }
                        }
                    }
                } else { // Unconditionally modify the whole range
                    previousRanges.add(Pair.of(originalLeft, originalRight));
                }
            }
            //Compact the ranges
            List<Pair<Long,Long>> compactedRanges = new ArrayList<>();
            previousRanges.sort(Comparator.comparing(Pair::getLeft));
            Long left = previousRanges.getFirst().getLeft();
            Long right = previousRanges.getFirst().getRight();
            for (int j = 1; j < previousRanges.size(); j++) {
                 final var previousRange = previousRanges.get(j);
                 if (previousRange.getLeft() > right + 1) { // new range
                     compactedRanges.add(Pair.of(left,right));
                     left = previousRange.getLeft();
                     right = previousRange.getRight();
                 } else if (previousRange.getRight() > right) { // extend the current range
                     right = previousRange.getRight();
                 }
            }
            compactedRanges.add(Pair.of(left,right));
            ranges = compactedRanges;
        }
        long totalLocations = 0;
        for (final var range : ranges) {
            totalLocations += (range.getRight() - range.getLeft()) + 1;
        }
        return totalLocations;
    }

}
