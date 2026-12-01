package aoc2026;

import aoc.Day;
import aoc.ResourceLines;

import java.util.Comparator;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Day1 implements Day {
    @Override
    public String part1(Stream<String> input) {
        return "%s".formatted(sortStats(input, Map.Entry.<Integer, Long>comparingByValue().reversed()));
    }

    @Override
    public String part2(Stream<String> input) {
        return "%s".formatted(sortStats(input, Map.Entry.comparingByValue()));
    }

    private Integer sortStats(Stream<String> input, Comparator<Map.Entry<Integer, Long>> entryComparator){
        return input.map(Integer::parseInt)
            .collect(Collectors.groupingBy(n -> n, Collectors.counting()))
            .entrySet().stream()
            .sorted(entryComparator)
            .map(Map.Entry::getKey)
            .limit(3)
            .reduce(1, (i1, i2) -> i1 * i2);
    }

    @Override
    public Stream<String> input() {
        return ResourceLines.lines("/aoc2026/day1.txt");
    }
}
