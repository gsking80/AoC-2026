package king.greg.aoc2026;

import org.apache.commons.lang3.tuple.Pair;

import java.awt.*;
import java.util.*;
import java.util.List;

public class Day10 {

    static final List<Point> transforms = Arrays.asList(new Point(0, -1), new Point(1, 0),
            new Point(0, 1), new Point(-1, 0));

    final List<Region> regions = new ArrayList<>();

    public Day10 (final List<String> lines) {
        int y = 0;
        Region region = new Region();
        for (var line : lines) {
            if (line.isBlank()){
                y = 0;
                regions.add(region);
                region = new Region();
            }
            for (int x = 0; x < line.length(); x++) {
                switch (line.charAt(x)) {
                    case '.' ->  region.map.add(new Point(x,y));
                    case 'S' -> {
                        region.shelters.add(new Point(x,y));
                        region.map.add(new Point(x,y));
                    }
                    case '@' -> {
                        region.map.add(new Point(x,y));
                        region.robots.add(new Point(x,y));
                    }
                }
            }
            y++;
        }
        regions.add(region);
    }

    public long fewestMoves(boolean broadcast) {
        long moves = 1;
        for (final var region: regions) {
            moves *= broadcast ? fewestMovesBroadcast(region) : fewestMoves(region);
        }
        return moves;
    }

    private int fewestMovesBroadcast(final Region region) {
        region.computeDistances();
        final Map <State, Integer> visited = new HashMap<>();
        final var queue = initQueue();
        visited.put(State.of(region.robots), 0);
        queue.add(Pair.of(region.robots, region.robots.stream().mapToInt(region.shelterDistances::get).max().orElse(0)));
        while(!queue.isEmpty()) {
            var currentLocations = queue.poll();
            var moves = visited.get(State.of(currentLocations.getLeft()));
            if (region.shelters.containsAll(currentLocations.getLeft())) {
                return moves;
            }
            for (final var transform: transforms) {
                final List<Point> nextLocations = new ArrayList<>();
                for (final var currentLocation: currentLocations.getLeft()) {
                    final var potentialNext = new Point(currentLocation.x + transform.x, currentLocation.y + transform.y);
                    nextLocations.add(region.map.contains(potentialNext) ? potentialNext : currentLocation);
                }
                final State nextState = State.of(nextLocations);
                if (visited.containsKey(nextState) && visited.get(nextState) <= moves + 1) {
                    continue;
                }
                visited.put(nextState, moves + 1);
                queue.add(Pair.of(nextLocations, moves + 1 + nextLocations.stream().mapToInt(region.shelterDistances::get).max().orElse(0)));
            }
        }

        return 0;
    }

    private PriorityQueue<Pair<List<Point>,Integer>> initQueue() {
        return new PriorityQueue<>(10, Comparator.comparingInt(Pair::getRight));
    }

    private int fewestMoves(final Region region) {
        int moves = 0;
        for (final var robot : region.robots) {
            moves += fewestMoves(robot, region);
        }
        return moves;
    }

    private int fewestMoves(final Point robot, final Region region) {
        final Map <Point, Integer> visited = new HashMap<>();
        final Deque<Point> queue = new ArrayDeque<>();
        visited.put(new Point(robot), 0);
        queue.add(robot);
        while(!queue.isEmpty()) {
            var current = queue.pop();
            var moves = visited.get(current);
            for (final Point next : getNext(current)) {
                if (visited.containsKey(next)) {
                    continue;
                }
                if(region.shelters.contains(next)) {
                    return moves + 1;
                }
                if(region.map.contains(next)) {
                    visited.put(next, moves + 1);
                    queue.add(next);
                }
            }
        }
        return -1;
    }

    private static Set<Point> getNext(final Point current) {
        return Set.of(new Point(current.x, current.y + 1),
                new Point(current.x, current.y - 1),
                new Point(current.x + 1, current.y),
                new Point(current.x - 1, current.y));
    }

    private static class Region {
        final Set<Point> map = new HashSet<>();
        final Set<Point> shelters = new HashSet<>();
        final List<Point> robots = new ArrayList<>();
        final Map<Point,Integer> shelterDistances = new HashMap<>();

        public void computeDistances() {
            for (final Point point: shelters) {
                final Deque<Point> queue = new ArrayDeque<>();
                shelterDistances.put(new Point(point), 0);
                queue.add(point);
                while(!queue.isEmpty()) {
                    var current = queue.pop();
                    var moves = shelterDistances.get(current);
                    for (final Point next : getNext(current)) {
                        if (shelterDistances.containsKey(next)) {
                            continue;
                        }
                        if(map.contains(next)) {
                            shelterDistances.put(next, moves + 1);
                            queue.add(next);
                        }
                    }
                }
            }
        }
    }

    private static final class State {
        private final int[] packedPoints;
        private final int hash;

        public static State of(List<Point> points) {
            int[] pts = new int[points.size()];
            for (int i = 0; i < points.size(); i++) {
                final Point point = points.get(i);
                pts[i] = (point.x << 16) | (point.y & 0xFFFF);
            }
            return new State(pts);
        }

        private State(int[] packedPoints) {
            this.packedPoints = packedPoints;
            this.hash = Arrays.hashCode(packedPoints);
        }

        @Override
        public int hashCode() {
            return hash;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof State other)) return false;
            // Fast-fail on cached hash before comparing array elements
            return this.hash == other.hash && Arrays.equals(this.packedPoints, other.packedPoints);
        }
    }
}
