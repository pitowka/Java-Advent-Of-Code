package aoc2026;

import aoc.ResourceLines;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;

class Day1Test {

    public static final String INPUT = """
        57
        57
        55
        57
        76
        78
        57
        45
        43
        78
        43
        76
        43
        78
        57
        45
        57
        76
        43
        43
        76
        """;

    @Test
    void part1() {
        Assertions.assertEquals(
            "186276",
            new Day1().part1(ResourceLines.lines(
                new ByteArrayInputStream(INPUT.getBytes(StandardCharsets.UTF_8))
            ))
        );
    }

    @Test
    void part2() {
        Assertions.assertEquals(
            "193050",
            new Day1().part2(ResourceLines.lines(
                new ByteArrayInputStream(INPUT.getBytes(StandardCharsets.UTF_8))
            ))
        );
    }
}