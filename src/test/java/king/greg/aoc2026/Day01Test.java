package king.greg.aoc2026;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Objects;

class Day01Test {

    @Test
    void testSample1() throws URISyntaxException, IOException {
        final var lines = Files.readAllLines(Paths.get(
                Objects.requireNonNull(getClass().getClassLoader().getResource("Day01/sample1.txt"))
                        .toURI()));
        final Day01 day01 = new Day01(lines);
        Assertions.assertThat(day01.common(false)).isEqualTo(186276);
    }

    @Test
    void testSolution1() throws URISyntaxException, IOException {
        final var lines = Files.readAllLines(Paths.get(
                Objects.requireNonNull(getClass().getClassLoader().getResource("Day01/input.txt"))
                        .toURI()));
        final Day01 day01 = new Day01(lines);
        Assertions.assertThat(day01.common(false)).isEqualTo(129518750);
    }

    @Test
    void testSolution2() throws URISyntaxException, IOException {
        final var lines = Files.readAllLines(Paths.get(
                Objects.requireNonNull(getClass().getClassLoader().getResource("Day01/input.txt"))
                        .toURI()));
        final Day01 day01 = new Day01(lines);
        Assertions.assertThat(day01.common(true)).isEqualTo(284756420);
    }

}