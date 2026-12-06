package king.greg.aoc2026;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Objects;

class Day06Test {
    @Test
    void testSample1() throws URISyntaxException, IOException {
        final var lines = Files.readAllLines(Paths.get(
                Objects.requireNonNull(getClass().getClassLoader().getResource("Day06/sample1.txt"))
                        .toURI()));
        final Day06 day06 = new Day06(lines);
        Assertions.assertThat(day06.center()).isEqualTo(6);
    }

    @Test
    void testSolution1() throws URISyntaxException, IOException {
        final var lines = Files.readAllLines(Paths.get(
                Objects.requireNonNull(getClass().getClassLoader().getResource("Day06/input.txt"))
                        .toURI()));
        final Day06 day06 = new Day06(lines);
        Assertions.assertThat(day06.center()).isEqualTo(1142);
    }

    @Test
    void testSample2() throws URISyntaxException, IOException {
        final var lines = Files.readAllLines(Paths.get(
                Objects.requireNonNull(getClass().getClassLoader().getResource("Day06/sample1.txt"))
                        .toURI()));
        final Day06 day06 = new Day06(lines);
        Assertions.assertThat(day06.coordinates("7", "11,20", "10,22", "12,20")).isEqualTo("12,22");
    }

    @Test
    void testSolution2() throws URISyntaxException, IOException {
        final var lines = Files.readAllLines(Paths.get(
                Objects.requireNonNull(getClass().getClassLoader().getResource("Day06/input.txt"))
                        .toURI()));
        final Day06 day06 = new Day06(lines);
        Assertions.assertThat(day06.coordinates("2026", "47,30", "29,59", "56,35")).isEqualTo("35,57");
    }
}