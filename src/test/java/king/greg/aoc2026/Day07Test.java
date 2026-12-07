package king.greg.aoc2026;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Objects;

class Day07Test {
    @Test
    void testSample1() throws URISyntaxException, IOException {
        final var lines = Files.readAllLines(Paths.get(
                Objects.requireNonNull(getClass().getClassLoader().getResource("Day07/sample1.txt"))
                        .toURI()));
        final Day07 day07 = new Day07(lines);
        Assertions.assertThat(day07.findLocation("SHOVEL")).isEqualTo("10185,13797");
    }

    @Test
    void testSolution1() throws URISyntaxException, IOException {
        final var lines = Files.readAllLines(Paths.get(
                Objects.requireNonNull(getClass().getClassLoader().getResource("Day07/input.txt"))
                        .toURI()));
        final Day07 day07 = new Day07(lines);
        Assertions.assertThat(day07.findLocation("SHOVEL")).isEqualTo("10495,13511");
    }

    @Test
    void testSample2() throws URISyntaxException, IOException {
        final var lines = Files.readAllLines(Paths.get(
                Objects.requireNonNull(getClass().getClassLoader().getResource("Day07/sample1.txt"))
                        .toURI()));
        final Day07 day07 = new Day07(lines);
        Assertions.assertThat(day07.findLocationZ3("SHOVEL")).isEqualTo("10185,13797");
    }

    @Test
    void testSolution2() throws URISyntaxException, IOException {
        final var lines = Files.readAllLines(Paths.get(
                Objects.requireNonNull(getClass().getClassLoader().getResource("Day07/input.txt"))
                        .toURI()));
        final Day07 day07 = new Day07(lines);
        Assertions.assertThat(day07.findLocationZ3("X")).isEqualTo("14259,14236");
    }
}