package king.greg.aoc2026;

import java.util.List;

public class Day08 {

    final String seed;
    final int start;
    final int length;

    public Day08(final List<String> instructions) {
        seed = instructions.get(0).split(": ")[1];
        start = Integer.parseInt(instructions.get(1).split(": ")[1]);
        length = Integer.parseInt(instructions.get(2).split(": ")[1]);
    }

    public String password(final long offset) {

        final StringBuilder sb = new StringBuilder();

        for (long i = offset + start -1; i < offset + start + length - 1; i++) {
            long index = i;

            // reverse engineer the characters by triangular numbers
            long kStart = getCreationStep(index);
            for (long k = kStart; k >= 1; k--) {
                long prevLen = seed.length() + (k * (k - 1)) / 2;

                // Only apply step k's transformation if index falls inside the affected range
                if (index >= prevLen) {
                    long shift = index - prevLen;
                    long subStart = k - 1;
                    index = subStart + (k - 1 - shift);
                }
            }
            sb.append(seed.charAt((int) index));
        }
        return sb.toString();
    }

    private long getCreationStep(long index) {
        if (index < seed.length()) {
            return 0;
        }
        long needed = index - seed.length() + 1;
        return (long) Math.ceil((Math.sqrt(8 * needed + 1) - 1) / 2);
    }

}
