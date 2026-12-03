package aoc2026;

import aoc.Day;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Day3 implements Day {
    record Point(Integer x, Integer y) {
        Integer maxIdx(){
            return Math.max(x, y);
        }

        Set<Point> squarePoints(Integer sideLength){
            return Set.of(
                this,
                new Point(x + sideLength, y),
                new Point(x, y + sideLength),
                new Point(x + sideLength, y + sideLength)
            );
        }

        List<Set<Point>> squarePointsMore(Integer steps){
            return Stream.concat(
                Stream.of(squarePoints(steps)),
                IntStream.range(1, steps)
                    .mapToObj(i -> Set.of(
                        new Point(x + i, y + steps - i),
                        new Point(x + i - (steps - i), y + steps),
                        new Point(x + i - (steps - i) - i, y + steps - (steps - i))
                    ))
            ).toList();
        }
    }

    @Override
    public Integer part1(Stream<String> input) {
        var map = input.toList();
        var maxIdx = map.size();
        var points = points(map);

        return Math.toIntExact(points.stream()
            .mapToLong(p ->
                IntStream.range(1, maxIdx - p.maxIdx())
                    .mapToObj(p::squarePoints)
                    .filter(points::containsAll)
                    .count()).sum());
    }

    @Override
    public Integer part2(Stream<String> input) {
        var map = input.toList();
        var maxIdx = map.size();
        var points = points(map);

        return Math.toIntExact(points.stream()
            .mapToLong(p ->
                IntStream.range(1, maxIdx)
                    .mapToObj(p::squarePointsMore)
                    .flatMap(List::stream)
                    //.peek(s -> IO.println("%s: %s".formatted(p, s)))
                    .filter(points::containsAll)
                    .count()).sum());
    }

    private Set<Point> points(List<String> map){
        return IntStream.range(0, map.size())
            .boxed()
            .flatMap(y -> {
                var line = map.get(y);
                return IntStream.range(0, line.length())
                    .filter(x -> line.charAt(x) == '#')
                    .mapToObj(x -> new Point(x, y));
            })
            .collect(Collectors.toSet());
    }

    @Override
    public String inputClassPath() {
        return "/aoc2026/day3.txt";
    }
}
