package king.greg.aoc2026;

import org.assertj.core.api.Assertions;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Objects;

class Day02Test {

    @Test
    void testSample1() {
        final Day02 day02 = new Day02("roygbv");
        Assertions.assertThat(day02.distance()).isEqualTo(11);
    }

    @Test
    void testSolution1() throws URISyntaxException, IOException {
        final var lines = Files.readAllLines(Paths.get(
                Objects.requireNonNull(getClass().getClassLoader().getResource("Day02/input.txt"))
                        .toURI()));
        final Day02 day02 = new Day02(lines.getFirst());
        Assertions.assertThat(day02.distance()).isEqualTo(3883);
    }

    @Test
    void testSample2() {
        final Day02 day02 = new Day02("rybryb");
        Assertions.assertThat(day02.longestDistance()).isEqualTo(32);
    }

    @Test
    void testSolution2() throws URISyntaxException, IOException {
        final var lines = Files.readAllLines(Paths.get(
                Objects.requireNonNull(getClass().getClassLoader().getResource("Day02/input.txt"))
                        .toURI()));
        final Day02 day02 = new Day02(lines.getFirst());
        Assertions.assertThat(day02.longestDistance()).isEqualTo(6367);
    }

}