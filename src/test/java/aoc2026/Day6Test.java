package aoc2026;

import org.junit.jupiter.api.Test;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class Day6Test {
    @Test
    void example(){
        assertEquals(
            6,
            new Day6().part1(Stream.of(
                "7-8",
                "6-9,8",
                "1-4,6",
                "5-7,6,2",
                "9-2,4",
                "3-1",
                "8-3"
            )));
    }
}