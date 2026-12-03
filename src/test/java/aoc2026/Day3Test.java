package aoc2026;

import aoc.ResourceLines;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.*;

class Day3Test {
    @Test
    void _1() {
        assertEquals(
            1,
            new Day3().part1(
                ResourceLines.lines(
                    new ByteArrayInputStream("""
                   .#..#
                   .....
                   .....
                   .#..#
                   .....""".getBytes(StandardCharsets.UTF_8)))
            )
        );
    }


    @Test
    void _30() {
        assertEquals(
            30,
            new Day3().part1(
                ResourceLines.lines(
                    new ByteArrayInputStream("""
                   #####
                   #####
                   #####
                   #####
                   #####""".getBytes(StandardCharsets.UTF_8)))
            )
        );
    }

    @Test
    void _5() {
        assertEquals(
            5,
            new Day3().part1(
                ResourceLines.lines(
                    new ByteArrayInputStream("""
                       #.#.#
                       .....
                       #.#.#
                       .....
                       #.#.#""".getBytes(StandardCharsets.UTF_8)))
            )
        );
    }

    @Test
    void part2_1() {
        assertEquals(
            1,
            new Day3().part2(
                ResourceLines.lines(
                    new ByteArrayInputStream("""
                       ..#..
                       .....
                       #...#
                       .....
                       ..#..""".getBytes(StandardCharsets.UTF_8)))
            )
        );
    }
}