package king.greg.aoc2026;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Objects;

class Day12Test {
    @Test
    void testSample1() throws URISyntaxException, IOException {
        final var lines = Files.readAllLines(Paths.get(
                Objects.requireNonNull(getClass().getClassLoader().getResource("Day12/sample1.txt"))
                        .toURI()));
        final Day12 day12 = new Day12(lines);
        Assertions.assertThat(day12.shortest(0)).isEqualTo(40);
    }

    @Test
    void testSample1a() throws URISyntaxException, IOException {
        final var lines = Files.readAllLines(Paths.get(
                Objects.requireNonNull(getClass().getClassLoader().getResource("Day12/sample1.txt"))
                        .toURI()));
        final Day12 day12 = new Day12(lines);
        Assertions.assertThat(day12.shortest(8)).isEqualTo(19472200);
    }

    @Test
    void testSolution1() throws URISyntaxException, IOException {
        final var lines = Files.readAllLines(Paths.get(
                Objects.requireNonNull(getClass().getClassLoader().getResource("Day12/input.txt"))
                        .toURI()));
        final Day12 day12 = new Day12(lines);
        Assertions.assertThat(day12.shortest(8)).isEqualTo(919011602693118L);
    }
}