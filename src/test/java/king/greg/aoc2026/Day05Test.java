package king.greg.aoc2026;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Objects;

class Day05Test {
    @Test
    void testSample1() throws URISyntaxException, IOException {
        final var lines = Files.readAllLines(Paths.get(
                Objects.requireNonNull(getClass().getClassLoader().getResource("Day05/sample1.txt"))
                        .toURI()));
        final Day05 day05 = new Day05(lines.getFirst());
        Assertions.assertThat(day05.sum(3)).isEqualTo(4268);
    }

    @Test
    void testSolution1() throws URISyntaxException, IOException {
        final var lines = Files.readAllLines(Paths.get(
                Objects.requireNonNull(getClass().getClassLoader().getResource("Day05/input.txt"))
                        .toURI()));
        final Day05 day05 = new Day05(lines.getFirst());
        Assertions.assertThat(day05.sum(3)).isEqualTo(25282);
    }

    @Test
    void testSample2() throws URISyntaxException, IOException {
        final var lines = Files.readAllLines(Paths.get(
                Objects.requireNonNull(getClass().getClassLoader().getResource("Day05/sample1.txt"))
                        .toURI()));
        final Day05 day05 = new Day05(lines.getFirst());
        Assertions.assertThat(day05.sum(-1)).isEqualTo(35332647);
    }

    @Test
    void testSolution2() throws URISyntaxException, IOException {
        final var lines = Files.readAllLines(Paths.get(
                Objects.requireNonNull(getClass().getClassLoader().getResource("Day05/input.txt"))
                        .toURI()));
        final Day05 day05 = new Day05(lines.getFirst());
        Assertions.assertThat(day05.sum(-1)).isEqualTo(43083850);
    }
}