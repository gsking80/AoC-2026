package king.greg.aoc2026;

import org.apache.commons.collections4.BidiMap;
import org.apache.commons.collections4.bidimap.DualHashBidiMap;

import java.awt.*;
import java.util.*;
import java.util.List;
import java.util.stream.Collectors;

public class Day06 {

    final BidiMap<String, Point> lights;
    final int squareSize;

    public Day06(final List<String> lines) {
        final Map<String, Set<String>> connections = new HashMap<>();
        for (final String line : lines) {
            final var parts = line.split("-");
            final String left = parts[0];
            final var right = parts[1].split(",");
            connections.merge(left, new HashSet<>(Set.of(right)), (oldSet, newSet) -> {
                oldSet.addAll(newSet);
                return oldSet;
            });
            for (String s : right) {
                connections.merge(s, new HashSet<>(Set.of(left)), (oldSet, newSet) -> {
                    oldSet.addAll(newSet);
                    return oldSet;
                });
            }
        }

        squareSize = (int) Math.sqrt(connections.size());
        lights = new DualHashBidiMap<>();
        var corners = connections.entrySet().stream().filter(s -> s.getValue().size() == 2).map(Map.Entry::getKey).collect(Collectors.toSet());
        var edges = connections.entrySet().stream().filter(s -> s.getValue().size() < 4).map(Map.Entry::getKey).collect(Collectors.toSet());
        var startCorner = corners.iterator().next();
        lights.put(startCorner, new Point(0,0));
        for (int x = 0; x < squareSize - 1; x++) {
            final var currentValue = lights.getKey(new Point(x,0));
            final var neighbors = new HashSet<>(connections.get(currentValue));
            neighbors.removeAll(lights.keySet());
            neighbors.retainAll(edges);
            lights.put(neighbors.iterator().next(), new Point(x + 1, 0));
        }
        for (int y = 1; y < squareSize; y++) {
            for (int x = 0; x < squareSize; x++) {
                final var currentValue = lights.getKey(new Point(x,y - 1));
                final var neighborLights = new HashSet<>(connections.get(currentValue));
                neighborLights.removeAll(lights.keySet());
                lights.put(neighborLights.iterator().next(), new Point(x, y));
            }
        }
    }

    public int center() {
        final int middle = squareSize / 2;
        return Integer.parseInt(lights.getKey(new Point(middle, middle)));
    }

    public String coordinates(final String testId, final String calibrate1, final String calibrate2, final String calibrate3) {
        final var grid1 = lights.get("1");
        final var real1 = point(calibrate1);
        final var grid2 = lights.get("2");
        final var real2 = point(calibrate2);
        final var grid3 = lights.get("3");
        final var real3 = point(calibrate3);

        final var gridRiseA = grid2.y - grid1.y;
        final var gridRunA = grid2.x - grid1.x;
        final var gridRiseB = grid3.y - grid1.y;
        final var gridRunB = grid3.x - grid1.x;
        final var realRiseA = real2.y - real1.y;
        final var realRunA = real2.x - real1.x;
        final var realRiseB = real3.y - real1.y;
        final var realRunB = real3.x - real1.x;

        final var gridDeterminant = (gridRunA *  gridRiseB) - (gridRunB * gridRiseA);
        final var ax = ((realRunA * gridRiseB) - (realRunB * gridRiseA)) / gridDeterminant;
        final var ay = ((realRiseA * gridRiseB) - (realRiseB * gridRiseA)) / gridDeterminant;
        final var bx = ((gridRunA * realRunB) - (gridRunB * realRunA)) / gridDeterminant;
        final var by = ((gridRunA * realRiseB) - (gridRunB * realRiseA)) / gridDeterminant;

        final var realZeroX = real1.x - (ax * grid1.x) - (bx * grid1.y);
        final var realZeroY = real1.y - (ay * grid1.x) - (by * grid1.y);

        final var gridTestId = lights.get(testId);

        final var realIdX = (ax * gridTestId.x) + (bx * gridTestId.y) + realZeroX;
        final var realIdY = (ay * gridTestId.x) + (by * gridTestId.y) + realZeroY;

        return realIdX + "," + realIdY;
    }

    private Point point(final String coordinate) {
        final var parts = coordinate.split(",");
        return new Point(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]));
    }

}
