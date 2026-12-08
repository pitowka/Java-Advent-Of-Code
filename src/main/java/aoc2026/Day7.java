package aoc2026;

import aoc.ResourceLines;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Day7 {
    public record Point(Integer x, Integer y){
        Point move(Point offset){
            return new Point(x + offset.x, y + offset.y);
        }

        Point halfBetween(Point other){
            return new Point(
                x - ((x - other.x) / 2),
                y - ((y - other.y) / 2));
        }
    }

    public sealed interface Coordinate
        permits Coordinate.BetweenCoordinate, Coordinate.AtCoordinate, Coordinate.FromCoordinate {
        Optional<Point> coordinate(Map<String, List<Coordinate>> coordinates);
        String name();
        List<String> otherNames();

        Stream<Coordinate> othersCommands();

        static List<Coordinate> othersCommands(String otherThanName, Map<String, List<Coordinate>> coordinates){
            return coordinates.values().stream()
                .flatMap(List::stream)
                .filter(c -> !c.name().equals(otherThanName))
                .filter(c -> c.otherNames().contains(c.name()))
                .flatMap(Coordinate::othersCommands)
                .toList();
        }

        Pattern AT = Pattern.compile("([A-Z]+) is at (.+),(.+)");
        Pattern FROM = Pattern.compile("([A-Z]+) is (.+),(.+) from ([A-Z]+)");
        Pattern BETWEEN = Pattern.compile("([A-Z]+) is between ([A-Z]+) and ([A-Z]+)");
        static Stream<Coordinate> factory(String coordinate){
            Matcher atMatcher = AT.matcher(coordinate);
            if(atMatcher.matches()){
                return Stream.of(new AtCoordinate(
                    atMatcher.group(1),
                    new Point(
                        Integer.parseInt(atMatcher.group(2)),
                        Integer.parseInt(atMatcher.group(3)))));
            }

            Matcher fromMatcher = FROM.matcher(coordinate);
            if(fromMatcher.matches()){
                return Stream.of(new FromCoordinate(
                    fromMatcher.group(1),
                    new Point(
                        Integer.parseInt(fromMatcher.group(2)),
                        Integer.parseInt(fromMatcher.group(3))),
                    fromMatcher.group(4))

//                    new FromCoordinate(
//                        fromMatcher.group(4),
//                        new Point(
//                            -Integer.parseInt(fromMatcher.group(2)),
//                            -Integer.parseInt(fromMatcher.group(3))),
//                        fromMatcher.group(1))
                    );
            }

            Matcher betweenMatcher = BETWEEN.matcher(coordinate);
            if(betweenMatcher.matches()){
                return Stream.of(new BetweenCoordinate(
                    betweenMatcher.group(1),
                    betweenMatcher.group(2),
                    betweenMatcher.group(3)));
            }

            throw new IllegalArgumentException("Unknown coordinate: " + coordinate);
        }

        // JTG is -127,+219 from JV
        record FromCoordinate(String name, Point moveFrom, String from) implements Coordinate {
            @Override
            public Optional<Point> coordinate(Map<String, List<Coordinate>> coordinates) {
                IO.println(name + " from "+from);
                return coordinates.getOrDefault(from, Coordinate.othersCommands(name, coordinates)).stream()
                    .map(c -> c.coordinate(coordinates))
                    .flatMap(Optional::stream)
                    .map(p -> p.move(moveFrom))
                    .findFirst();
            }

            @Override
            public List<String> otherNames() {
                return List.of(from);
            }

            @Override
            public Stream<Coordinate> othersCommands() {
                return Stream.of(
                    new FromCoordinate(
                        from,
                        new Point(
                            -moveFrom.x(),
                            -moveFrom.y()),
                        name));
            }
        }

        // W is at 18347,15587
        record AtCoordinate(String name, Point point) implements Coordinate {
            @Override
            public Optional<Point> coordinate(Map<String, List<Coordinate>> coordinates) {
                IO.println("AtCoordinate: " + name);
                return Optional.of(point);
            }

            @Override
            public List<String> otherNames() {
                return List.of();
            }

            @Override
            public Stream<Coordinate> othersCommands() {
                return Stream.empty();
            }
        }

        // HJ is between SFQ and PWSR
        record BetweenCoordinate(String name, String between1, String between2) implements Coordinate {
            @Override
            public Optional<Point> coordinate(Map<String, List<Coordinate>> coordinates) {
                IO.println(name + " between "+between1+" and "+between2);
                Optional<Point> first = coordinates.getOrDefault(between1, Coordinate.othersCommands(name, coordinates)).stream()
                    .map(c -> c.coordinate(coordinates))
                    .flatMap(Optional::stream)
                    .findFirst();

                Optional<Point> second = coordinates.getOrDefault(between2, Coordinate.othersCommands(name, coordinates)).stream()
                    .map(c -> c.coordinate(coordinates))
                    .flatMap(Optional::stream)
                    .findFirst();

                if(first.isPresent() && second.isPresent()){
                    return Optional.of(first.get().halfBetween(second.get()));
                }else{
                    return Optional.empty();
                }
            }

            @Override
            public List<String> otherNames() {
                return List.of();
                //return List.of(between1, between2);
            }

            @Override
            public Stream<Coordinate> othersCommands() {
                return Stream.empty();
            }
        }
    }

    String part1(Stream<String> input){
        return findCoordinate("SHOVEL", input);
    }

    String part2(Stream<String> input){
        return findCoordinate("X", input);
    }

    private String findCoordinate(String name, Stream<String> input){
        Map<String, List<Coordinate>> coordinates = input.flatMap(Coordinate::factory)
            .collect(Collectors.groupingBy(Coordinate::name));

        Point shovel = coordinates.get(name)
            .stream().map(c -> c.coordinate(coordinates))
            .flatMap(Optional::stream)
            .findFirst().orElseThrow();

        return "%s,%s".formatted(shovel.x(), shovel.y());
    }

    static void main() {
        Day7 day7 = new Day7();
        System.out.println(day7.part1(ResourceLines.lines("/aoc2026/day7.txt")));
        System.out.println(day7.part2(ResourceLines.lines("/aoc2026/day7.txt")));
    }
}
