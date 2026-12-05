package aoc2026;

import org.junit.jupiter.api.Test;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class Day4Test {

    @Test
    void part1() {
        assertEquals(16,
            new Day4().part1(Stream.of(
                "rgbrgbrgbr",
                "?rv",
                "o??v???y",
                "??bg?v??",
                "??b?????",
                "???"))
        );
    }
}
