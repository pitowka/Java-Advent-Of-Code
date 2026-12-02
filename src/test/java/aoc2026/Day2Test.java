package aoc2026;

import org.junit.jupiter.api.Test;

import java.util.stream.Stream;

import static aoc2026.Day2.*;
import static org.junit.jupiter.api.Assertions.*;

class Day2Test {
    public static final String INPUT = "obbvb";

    @Test
    void sameColor(){
        Integer distance = Step.distance("b", "b");
        assertEquals(6, distance);
    }

    @Test
    void forwardColor(){
        Integer distance = Step.distance("o", "b");
        assertEquals(3, distance);
    }

    @Test
    void backwardColor(){
        Integer distance = Step.distance("v", "b");
        assertEquals(5, distance);
    }

    @Test
    void part1() {
        Integer result = new Day2().part1(Stream.of(INPUT));
        assertEquals(16, result);
    }

    @Test
    void rybryb() {
        Integer result = new Day2().part2(Stream.of("rybryb"));
        assertEquals(32, result);
    }

    @Test
    void vrvbvg() {
        Integer result = new Day2().part2(Stream.of("vrvbvg"));
        assertEquals(33, result);
    }

    @Test
    void groovyyoyo() {
        Integer result = new Day2().part2(Stream.of("groovyyoyo"));
        assertEquals(55, result);
    }

    @Test
    void roygbvroygbvroygbv() {
        Integer result = new Day2().part2(Stream.of("roygbvroygbvroygbv"));
        assertEquals(103, result);
    }
}