package king.greg.aoc2026;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Objects;

class Day11Test {
    @Test
    void testSample1() throws URISyntaxException, IOException {
        final var lines = Files.readAllLines(Paths.get(
                Objects.requireNonNull(getClass().getClassLoader().getResource("Day11/sample1.txt"))
                        .toURI()));
        final Day11 day11 = new Day11(lines);
        Assertions.assertThat(day11.location(2026)).isEqualTo(3545);
    }

    @Test
    void testSolution1() throws URISyntaxException, IOException {
        final var lines = Files.readAllLines(Paths.get(
                Objects.requireNonNull(getClass().getClassLoader().getResource("Day11/input.txt"))
                        .toURI()));
        final Day11 day11 = new Day11(lines);
        Assertions.assertThat(day11.location(2026)).isEqualTo(7647170);
    }

    @Test
    void testSample2() throws URISyntaxException, IOException {
        final var lines = Files.readAllLines(Paths.get(
                Objects.requireNonNull(getClass().getClassLoader().getResource("Day11/sample1.txt"))
                        .toURI()));
        final Day11 day11 = new Day11(lines);
        Assertions.assertThat(day11.possibleLocations(2026)).isEqualTo(40);
    }

    @Test
    void testSolution2() throws URISyntaxException, IOException {
        final var lines = Files.readAllLines(Paths.get(
                Objects.requireNonNull(getClass().getClassLoader().getResource("Day11/input.txt"))
                        .toURI()));
        final Day11 day11 = new Day11(lines);
        Assertions.assertThat(day11.possibleLocations(2026)).isEqualTo(210288458120528L);
    }
}