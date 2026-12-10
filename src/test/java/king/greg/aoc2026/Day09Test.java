package king.greg.aoc2026;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Objects;

class Day09Test {
    @Test
    void testSample1() throws URISyntaxException, IOException {
        final var lines = Files.readAllLines(Paths.get(
                Objects.requireNonNull(getClass().getClassLoader().getResource("Day09/sample1.txt"))
                        .toURI()));
        final Day09 day09 = new Day09(lines);
        Assertions.assertThat(day09.printPartial()).isEqualTo(290521);
    }

    @Test
    void testSolution1() throws URISyntaxException, IOException {
        final var lines = Files.readAllLines(Paths.get(
                Objects.requireNonNull(getClass().getClassLoader().getResource("Day09/input.txt"))
                        .toURI()));
        final Day09 day09 = new Day09(lines);
        Assertions.assertThat(day09.printPartial()).isEqualTo(7988213261L);
    }

    @Test
    void testSample2() throws URISyntaxException, IOException {
        final var lines = Files.readAllLines(Paths.get(
                Objects.requireNonNull(getClass().getClassLoader().getResource("Day09/sample1.txt"))
                        .toURI()));
        final Day09 day09 = new Day09(lines);
        Assertions.assertThat(day09.printFull()).isEqualTo(662985);
    }

    @Test
    void testSample2a() throws URISyntaxException, IOException {
        final var lines = Files.readAllLines(Paths.get(
                Objects.requireNonNull(getClass().getClassLoader().getResource("Day09/sample2.txt"))
                        .toURI()));
        final Day09 day09 = new Day09(lines);
        Assertions.assertThat(day09.printFull()).isEqualTo(2663193);
    }

    @Test
    void testSolution2() throws URISyntaxException, IOException {
        final var lines = Files.readAllLines(Paths.get(
                Objects.requireNonNull(getClass().getClassLoader().getResource("Day09/input.txt"))
                        .toURI()));
        final Day09 day09 = new Day09(lines);
        Assertions.assertThat(day09.printFull()).isEqualTo(8711660565L);
    }
}