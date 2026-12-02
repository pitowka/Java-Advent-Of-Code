package aoc2026;

import aoc.Day;
import aoc.ResourceLines;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Gatherers;
import java.util.stream.Stream;

public class Day2 implements Day {
    record Step(String color, int distance) {
        private static final String DISTANCES = "roygbv";
        public static Integer distance(String from, String to) {
            var distance = DISTANCES.indexOf(to) - DISTANCES.indexOf(from);
            return distance <= 0
                ? 6 + distance
                : distance;
        }

        public static Integer compare(String o1, String o2) {
            return  weight(o2) - weight(o1);
        }

        private static Integer weight(String color) {
            return "r".equals(color) ? DISTANCES.length() : DISTANCES.indexOf(color);
        }

        public Step next(String nextColor) {
            return new Step(nextColor, distance(color, nextColor));
        }
    }

    @Override
    public Integer part1(Stream<String> input) {
        return Stream.of(input.findFirst().orElseThrow().split(""))
            .gather(Gatherers.scan(() -> new Step("r", 0), Step::next))
            .mapToInt(Step::distance)
            .sum();
    }

    @Override
    public Integer part2(Stream<String> input) {
        return Stream.of(input.findFirst().orElseThrow().split(""))
            .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
            .entrySet().stream()
            .sorted(Map.Entry.comparingByKey(Step::compare))
            .gather(Gatherers.scan(
                () -> new Step("r", 0),
                (step, e) -> new Step(e.getKey(), 6*(e.getValue().intValue() - 1) + Step.distance(step.color, e.getKey()))))
            .mapToInt(Step::distance)
            .sum();
    }

    @Override
    public Stream<String> input() {
        return ResourceLines.lines("/aoc2026/day2.txt");
    }
}
