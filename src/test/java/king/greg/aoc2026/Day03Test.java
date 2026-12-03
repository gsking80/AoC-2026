package king.greg.aoc2026;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Objects;

class Day03Test {
    @Test
    void testSample1() throws URISyntaxException, IOException {
        final var lines = Files.readAllLines(Paths.get(
                Objects.requireNonNull(getClass().getClassLoader().getResource("Day03/sample1.txt"))
                        .toURI()));
        final Day03 day03 = new Day03(lines);
        Assertions.assertThat(day03.squares(false)).isEqualTo(1);
    }

    @Test
    void testSolution1() throws URISyntaxException, IOException {
        final var lines = Files.readAllLines(Paths.get(
                Objects.requireNonNull(getClass().getClassLoader().getResource("Day03/input.txt"))
                        .toURI()));
        final Day03 day03 = new Day03(lines);
        Assertions.assertThat(day03.squares(false)).isEqualTo(413);
    }

    @Test
    void testSample2() throws URISyntaxException, IOException {
        final var lines = Files.readAllLines(Paths.get(
                Objects.requireNonNull(getClass().getClassLoader().getResource("Day03/sample1.txt"))
                        .toURI()));
        final Day03 day03 = new Day03(lines);
        Assertions.assertThat(day03.squares(true)).isEqualTo(1);
    }

    @Test
    void testSolution2() throws URISyntaxException, IOException {
        final var lines = Files.readAllLines(Paths.get(
                Objects.requireNonNull(getClass().getClassLoader().getResource("Day03/input.txt"))
                        .toURI()));
        final Day03 day03 = new Day03(lines);
        Assertions.assertThat(day03.squares(true)).isEqualTo(2467);
    }
}