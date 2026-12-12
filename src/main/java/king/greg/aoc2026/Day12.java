package king.greg.aoc2026;

import org.apache.commons.lang3.tuple.Pair;

import java.awt.*;
import java.util.*;
import java.util.List;

public class Day12 {

    final Map<Character, Map<Point, Character>> mundaneMaps;
    final Map<Character, Map<Point, Character>> recursiveMaps;
    int maxLength;

    final Map<Integer, long[]> memo;

    private static final List<Point> DIRECTIONS = Arrays.asList(
            new Point(1, 0),
            new Point(0, -1),
            new Point(-1, 0),
            new Point(0, 1));

    public Day12(final List<String> lines) {
        mundaneMaps = new HashMap<>();
        recursiveMaps = new HashMap<>();
        int section = 0;
        char room = ' ';
        Map<Point, Character> mundane = new HashMap<>();
        Map<Point, Character> recursive = new HashMap<>();
        int y = 0;
        for (final String line: lines) {
            switch (section) {
                case 0 -> {
                    room = line.split("\"")[1].charAt(0);
                    section++;
                }
                case 1 -> section++;
                case 2 -> {
                    if (line.isBlank()) {
                        recursiveMaps.put(room, recursive);
                        recursive = new HashMap<>();
                        y = 0;
                        section++;
                    } else {
                        for (int x = 0; x < line.length(); x++) {
                            recursive.put(new Point(x,y), line.charAt(x));
                        }
                        y++;
                    }
                }
                case 3 -> {
                    if (line.isBlank()) {
                        mundaneMaps.put(room, mundane);
                        mundane = new HashMap<>();
                        y = 0;
                        section++;
                    } else {
                        for (int x = 0; x < line.length(); x++) {
                            mundane.put(new Point(x,y), line.charAt(x));
                        }
                        y++;
                    }
                }
                case 4 -> section = 0;
            }
        }
        mundaneMaps.put(room, mundane);
        maxLength = (int) Math.sqrt(mundane.size());
        memo = new HashMap<>();
    }

    public long shortest(final int recursions) {
        long[] shortest = shortest(0, recursions, 'T');
        return shortest[0];
    }

    private long[] shortest(final int direction, final int recursions, final char room) {
        final int key = memoKey(direction, room, recursions);
        if (memo.containsKey(key)) {
            return memo.get(key);
        }
        long[] shortest;
        if (recursions >= 0) {
            shortest = shortestRecursive(direction, recursions, room);
        } else {
            shortest = shortestMundane(direction, room);
        }
        memo.put(key, shortest);
        return shortest;
    }

    private long[] shortestRecursive(final int direction, final int recursions, final char roomId) {
        final var room = recursiveMaps.get(roomId);
        final long[] shortest = initShortest(direction);
        for(final Point startPoint: startPoints(direction)) {
            final Map<Integer, Long> distances = new HashMap<>();
            final Deque<Pair<Point,Integer>> queue = new ArrayDeque<>();
            distances.put(roomKey(startPoint, direction), 0L);
            queue.push(Pair.of(startPoint,direction));
            while (!queue.isEmpty()) {
                final var current = queue.pop();
                final var currentPoint = current.getLeft();
                final var currentDirection = current.getRight();
                final long distance = distances.get(roomKey(currentPoint,currentDirection));
                final var recursiveShortest = shortest(currentDirection, recursions - 1, room.get(currentPoint));
                for (int i = 0; i < 4; i++) {
                    if (recursiveShortest[i] != 0 && recursiveShortest[i] != Long.MAX_VALUE) {
                        final var delta = DIRECTIONS.get(i);
                        final var totalDistance = distance + recursiveShortest[i];
                        final var nextPoint = new Point(currentPoint.x + delta.x, currentPoint.y + delta.y);
                        if (nextPoint.x < 0 || nextPoint.x >= maxLength || nextPoint.y < 0 || nextPoint.y >= maxLength) {
                            if (totalDistance < shortest[i]) {shortest[i] = totalDistance;}
                        } else {
                            final var roomKey = roomKey(nextPoint, i);
                            final var previousBest = distances.get(roomKey);
                            if (null == previousBest || totalDistance + 1 < previousBest) {
                                distances.put(roomKey, totalDistance + 1);
                                queue.push(Pair.of(nextPoint, i));
                            }
                        }
                    }
                }
            }
        }
        return shortest;
//        return shortest(direction, recursions - 1, roomId);
    }

    private long[] shortestMundane(final int direction, final char roomId) {
        final var room = mundaneMaps.get(roomId);
        Point start = null;
        for (final Point startPoint : startPoints(direction)) {
            if (room.get(startPoint) == '.') {
                start = startPoint;
            }
        }
        final Map<Point,Long> distances = new HashMap<>();
        final Deque<Point> queue = new ArrayDeque<>();
        final long[]shortest = initShortest(direction);

        distances.put(start, 0L);
        queue.add(start);

        while (!queue.isEmpty()) {
            final Point position = queue.removeFirst();
            final long distance = distances.get(position);
            if (position.x == 0) {
                shortest[2] = distance;
            } else if (position.x == maxLength - 1) {
                shortest[0] = distance;
            } else if (position.y == 0) {
                shortest[1] = distance;
            } else if (position.y == maxLength - 1) {
                shortest[3] = distance;
            }
            for (final var nextDirection : DIRECTIONS) {
                final Point nextPoint = new Point(position.x + nextDirection.x, position.y + nextDirection.y);
                if (Objects.equals(room.get(nextPoint), '.') && !distances.containsKey(nextPoint)) {
                    distances.put(nextPoint, distance + 1);
                    queue.add(nextPoint);
                }
            }
        }
        return shortest;
    }

    final Set<Point> startPoints(final int direction) {
        final Set<Point> startPoints = new HashSet<>();
        switch(direction) {
            case 0 -> {
                for (int y = 0; y < maxLength; y++) {
                    startPoints.add(new Point(0, y));
                }
            }
            case 1 -> {
                for (int x = 0; x < maxLength; x++) {
                    startPoints.add(new Point(x, maxLength - 1));
                }
            }
            case 2 -> {
                for (int y = 0; y < maxLength; y++) {
                    startPoints.add(new Point(maxLength - 1, y));
                }
            }
            default -> {
                for (int x = 0; x < maxLength; x++) {
                    startPoints.add(new Point(x, 0));
                }
            }
        }
        return startPoints;
    }

    private static int roomKey(final Point point, final int direction) {
        return point.x << 7 | point.y << 2 | direction;
    }

    private static int memoKey(final int direction, final char room, final int recursions) {
        return ((direction & 0x7) << 20) | ((recursions & 0xF) << 16) | (room & 0xFFFF);
    }

    private static long[] initShortest(final int direction) {
        final long[] shortest = new long[4];
        Arrays.fill(shortest, Long.MAX_VALUE);
        switch(direction) {
            case 0 -> shortest[2] = 0L;
            case 1 -> shortest[3] = 0L;
            case 2 -> shortest[0] = 0L;
            case 3 -> shortest[1] = 0L;
        }
        return  shortest;
    }
}
