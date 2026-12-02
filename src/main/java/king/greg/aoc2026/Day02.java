package king.greg.aoc2026;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public record Day02(String program) {

    final static String order = "oygbvr";

    public int distance() {
        int totalDistance = 0;
        int position = 5;
        for (final char nextPoint: program.toCharArray()) {
            final int nextPosition = order.indexOf(nextPoint);
            int distance = nextPosition - position;
            if (distance <= 0) {
                distance += 6;
            }
            totalDistance += distance;
            position = nextPosition;
        }

        return totalDistance;
    }

    public int longestDistance() {
        final Map<Character,Long> frequencyMap = program.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        int[] distances = new int[6];
        for (int i = 0; i < order.length(); i++) {
            distances[i] = frequencyMap.getOrDefault(order.charAt(i), 0L).intValue();
        }
        int totalDistance = 0;
        int position = 5;
        for (int i = 5; i >= 0; i--) {
            if (distances[i] > 0) {
                totalDistance += (i - position) + 6;
                totalDistance += 6 * (distances[i] - 1);
                position = i;
            }
        }

        return totalDistance;
    }
}
