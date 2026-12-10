package king.greg.aoc2026;

import java.awt.*;
import java.util.*;
import java.util.List;

public class Day09 {

    char[][] board;
    final int maxX;
    final int maxY;

    public Day09(final List<String> input){
        board = input.stream().map(String::toCharArray).toArray(char[][]::new);
        maxY = board.length;
        maxX = board[0].length;
    }

    public long printPartial() {
        partialRepair();
        return printBoard();
    }

    public long printFull() {
        int targetLength = 0;
        for (int y = 0; y < maxY; y++) {
            for (int x = 0; x < maxX; x++) {
                if (board[y][x] != '#') {
                    targetLength++;
                }
            }
        }
        partialRepair();

        int maxOptions = 2;
        while (countDamage() > 0 && maxOptions <= 6) {
            boolean progress = false;
            for (int y = 0; y < maxY; y++) {
                for (int x = 0; x < maxX; x++) {
                    if (board[y][x] != '.') {
                        continue;
                    }
                    final var options = findOptions(y, x);
                    if (options.size() > maxOptions) {
                        continue;
                    }
                    final List<char[][]> survivors = new ArrayList<>();
                    for (final char option : options) {
                        final char[][] trial = tryOption(y, x, option, targetLength);
                        if (trial != null) {
                            survivors.add(trial);
                        }
                    }
                    if (survivors.isEmpty()) {
                        throw new IllegalStateException(x + "," + y
                                + " has no surviving option: something already on the board is wrong");
                    }
                    if (applyAgreement(survivors)) {
                        progress = true;
                    }
                }
            }
            System.out.println("damage=" + countDamage() + " maxOptions=" + maxOptions);
            maxOptions = progress ? 2 : maxOptions + 1;
        }

        if (countDamage() > 0) {
            for (final char[] row : board) {
                System.out.println(new String(row));
            }
            throw new IllegalStateException("Stuck with " + countDamage()
                    + " unknown cells: deduction rules aren't strong enough yet");
        }
        return printBoard();
    }

    private char[][] tryOption(final int y, final int x, final char option, final int targetLength) {
        final char[][] saved = board;
        final char[][] trial = copyBoard(saved);
        trial[y][x] = option;
        board = trial;
        try {
            partialRepair();
            return valid(targetLength) ? trial : null;
        } catch (final RuntimeException rte) {
            return null;
        } finally {
            board = saved;
        }
    }

    private boolean applyAgreement(final List<char[][]> survivors) {
        boolean changed = false;
        for (int y = 0; y < maxY; y++) {
            for (int x = 0; x < maxX; x++) {
                if (board[y][x] != '.') {
                    continue;
                }
                final char value = survivors.getFirst()[y][x];
                if (value == '.') {
                    continue;
                }
                boolean agree = true;
                for (final char[][] s : survivors) {
                    if (s[y][x] != value) {
                        agree = false;
                        break;
                    }
                }
                if (agree) {
                    board[y][x] = value;
                    changed = true;
                }
            }
        }
        if (changed) {
            partialRepair();
        }
        return changed;
    }

    private char[][] copyBoard(final char[][] source) {
        return Arrays.stream(source).map(char[]::clone).toArray(char[][]::new);
    }

    public boolean valid(final int targetLength) {
        final Set<Point> checked = new HashSet<>();
        for (int y = 0; y < maxY; y++) {
            for (int x = 0; x < maxX; x++) {
                if (board[y][x] != '.' && board[y][x] != '#') {
                    final Point start = new Point(x,y);
                    if (checked.contains(start)) {
                        continue;
                    }
                    final var queue = new ArrayDeque<Point>();
                    queue.add(start);
                    boolean loop = true;
                    while(!queue.isEmpty()) {
                        var location = queue.remove();
                        if (!checked.contains(location)) {
                            if (board[location.y][location.x] == '.') {
                                loop = false;
                            } else {
                                checked.add(location);
                                queue.addAll(getNeighbors(location, board[location.y][location.x]));
                            }
                        }
                    }
                    if (loop && checked.size() < targetLength) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public int countDamage() {
        int damage = 0;
        for (int y = 0; y < maxY; y++) {
            for (int x = 0; x < maxX; x++) {
                if (board[y][x] == '.') {
                    damage++;
                }
            }
        }
        return damage;
    }

    Set<Point> getNeighbors(final Point location, final char value) {
        return switch(value) {
            case '|' -> new HashSet<>(Set.of(new Point(location.x, location.y-1), new Point(location.x, location.y+1)));
            case '-' -> new HashSet<>(Set.of(new Point(location.x-1, location.y), new Point(location.x+1, location.y)));
            case 'F' -> new HashSet<>(Set.of(new Point(location.x, location.y+1), new Point(location.x+1, location.y)));
            case '7' -> new HashSet<>(Set.of(new Point(location.x-1, location.y), new Point(location.x, location.y+1)));
            case 'L' -> new HashSet<>(Set.of(new Point(location.x, location.y-1), new Point(location.x+1, location.y)));
            case 'J' -> new HashSet<>(Set.of(new Point(location.x-1, location.y), new Point(location.x, location.y-1)));
            default -> Set.of();
        };
    }

    private void partialRepair() {
        boolean changed = true;
        while (changed) {
            changed = false;
            for (int y = 0; y < maxY; y++) {
                for (int x = 0; x < maxX; x++) {
                    if (board[y][x] == '.') {
                        final char next = eval(y,x);
                        if (next != '.') {
                            board[y][x] = next;
                            changed = true;
                        }
                    }
                }
            }
        }
    }

    private char eval(final int y, final int x) {
        final Set<Character> options = findOptions(y, x);
        if (options.size() == 1) {
            return options.iterator().next();
        } else if (options.isEmpty()) {
            throw new RuntimeException(x + "," + y + " has no solution.");
        }
        return '.';
    }

    private Set<Character> findOptions(int y, int x) {
        if (board[y][x] != '.') {
            return Set.of(board[y][x]);
        }
        final Set<Character> options = new HashSet<>(Set.of('|', '-', 'F', '7', 'L', 'J'));
        if (x - 1 < 0 || "#|7J".indexOf(board[y][x -1]) != -1) {
            // Can't go left
            options.removeAll(Set.of('-', '7', 'J'));
        } else if ("-FL".indexOf(board[y][x -1]) != -1) {
            // Must go left
            options.removeAll(Set.of('|','F', 'L'));
        }
        if (x + 1 >= maxX || "#|FL".indexOf(board[y][x +1]) != -1) {
            // Can't go right
            options.removeAll(Set.of('-', 'F', 'L'));
        } else if ("-7J".indexOf(board[y][x +1]) != -1) {
            // Must go right
            options.removeAll(Set.of('|', '7', 'J'));
        }
        if (y - 1 < 0 || "#-LJ".indexOf(board[y -1][x]) != -1) {
            // Can't go up
            options.removeAll(Set.of('|','L', 'J'));
        } else if ("|F7".indexOf(board[y -1][x]) != -1) {
            // Must go up
            options.removeAll(Set.of('-','F', '7'));
        }
        if (y + 1 >= maxY || "#-F7".indexOf(board[y +1][x]) != -1) {
            // Can't go down
            options.removeAll(Set.of('|','F', '7'));
        } else if ("|LJ".indexOf(board[y +1][x]) != -1) {
            // MUST go down
            options.removeAll(Set.of('-','L', 'J'));
        }
        return options;
    }

    private long printBoard() {
        long cost = 0;
        for (int y = 0; y < board.length; y++) {
            for (int x = 0; x < board[y].length; x++) {
                cost += getCost(y, x);
            }
        }
        return cost;
    }

    private long getCost(int y, int x) {
        long positionFactor = 1 + y + (x * 1000L);
        return positionFactor * switch (board[y][x]) {
            case '|' -> 2;
            case '-' -> 3;
            case 'F' -> 5;
            case '7' -> 7;
            case 'L' -> 11;
            case 'J' -> 13;
            default -> 0;
        };
    }

}
