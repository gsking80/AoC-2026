package king.greg.aoc2026;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Objects;

class Day08Test {
    @Test
    void testSample1() throws URISyntaxException, IOException {
        final var lines = Files.readAllLines(Paths.get(
                Objects.requireNonNull(getClass().getClassLoader().getResource("Day08/sample1.txt"))
                        .toURI()));
        final Day08 day08 = new Day08(lines);
        Assertions.assertThat(day08.password(0)).isEqualTo("dceacbed");
    }

    @Test
    void testSolution1() throws URISyntaxException, IOException {
        final var lines = Files.readAllLines(Paths.get(
                Objects.requireNonNull(getClass().getClassLoader().getResource("Day08/input.txt"))
                        .toURI()));
        final Day08 day08 = new Day08(lines);
        Assertions.assertThat(day08.password(0)).isEqualTo("gsqcjhtqgsjhtnct");
    }

    @Test
    void testSample2() throws URISyntaxException, IOException {
        final var lines = Files.readAllLines(Paths.get(
                Objects.requireNonNull(getClass().getClassLoader().getResource("Day08/sample1.txt"))
                        .toURI()));
        final Day08 day08 = new Day08(lines);
        Assertions.assertThat(day08.password(100000000000000L)).isEqualTo("edebcaac");
    }

    @Test
    void testSolution2() throws URISyntaxException, IOException {
        final var lines = Files.readAllLines(Paths.get(
                Objects.requireNonNull(getClass().getClassLoader().getResource("Day08/input.txt"))
                        .toURI()));
        final Day08 day08 = new Day08(lines);
        Assertions.assertThat(day08.password(100000000000000L)).isEqualTo("jcqtnsjhtncgsjhq");
    }
}