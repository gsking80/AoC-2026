package king.greg.aoc2026;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Objects;

class Day10Test {
    @Test
    void testSample1() throws URISyntaxException, IOException {
        final var lines = Files.readAllLines(Paths.get(
                Objects.requireNonNull(getClass().getClassLoader().getResource("Day10/sample1.txt"))
                        .toURI()));
        final Day10 day10 = new Day10(lines);
        Assertions.assertThat(day10.fewestMoves(false)).isEqualTo(48384);
    }

    @Test
    void testSolution1() throws URISyntaxException, IOException {
        final var lines = Files.readAllLines(Paths.get(
                Objects.requireNonNull(getClass().getClassLoader().getResource("Day10/input.txt"))
                        .toURI()));
        final Day10 day10 = new Day10(lines);
        Assertions.assertThat(day10.fewestMoves(false)).isEqualTo(33525596160L);
    }

    @Test
    void testSample2() throws URISyntaxException, IOException {
        final var lines = Files.readAllLines(Paths.get(
                Objects.requireNonNull(getClass().getClassLoader().getResource("Day10/sample1.txt"))
                        .toURI()));
        final Day10 day10 = new Day10(lines);
        Assertions.assertThat(day10.fewestMoves(true)).isEqualTo(11424);
    }

    @Test
    void testSolution2() throws URISyntaxException, IOException {
        final var lines = Files.readAllLines(Paths.get(
                Objects.requireNonNull(getClass().getClassLoader().getResource("Day10/input.txt"))
                        .toURI()));
        final Day10 day10 = new Day10(lines);
        Assertions.assertThat(day10.fewestMoves(true)).isEqualTo(620928000);
    }

}