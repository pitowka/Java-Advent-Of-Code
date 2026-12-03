package aoc2016;

import org.junit.jupiter.api.Test;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class Day1Test {

    @Test
    void R2L3() {
        assertEquals(5, new Day1().part1(Stream.of("R2, L3")));
    }

    @Test
    void R2R2R2() {
        assertEquals(2, new Day1().part1(Stream.of("R2, R2, R2")));
    }

    @Test
    void R5L5R5R3() {
        assertEquals(12, new Day1().part1(Stream.of("R5, L5, R5, R3")));
    }

    @Test
    void part2(){
        assertEquals(4, new Day1().part2(Stream.of("R8, R4, R4, R8")));
    }
}