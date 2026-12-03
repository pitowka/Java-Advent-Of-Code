package aoc2016;

import aoc.Day;

import java.util.HashSet;
import java.util.stream.Gatherers;
import java.util.stream.Stream;

class Day1 implements Day {
    record Point(Integer x, Integer y){
        public Point(){
            this(0, 0);
        }

        Integer distanceFromOrigin() {
            return Math.abs(x) + Math.abs(y);
        }
    }

    record Coordinate(Direction heading, Point point) {
        enum Direction {
            N, S, E, W;

            Direction left() {
                return switch (this) {
                    case N -> W;
                    case S -> E;
                    case E -> N;
                    case W -> S;
                };
            }

            Direction right() {
                return switch (this) {
                    case N -> E;
                    case S -> W;
                    case E -> S;
                    case W -> N;
                };
            }

        }

        public Coordinate() {
            this(Direction.N, new Point());
        }

        Integer distanceFromOrigin() {
            return point.distanceFromOrigin();
        }

        Coordinate move(String direction) {
            var newHeading = switch(direction.substring(0, 1)){
                case "R" -> this.heading.right();
                case "L" -> this.heading.left();
                default -> throw new IllegalArgumentException("Invalid direction: " + direction);
            };

            var step = Integer.valueOf(direction.substring(1));

            return switch (newHeading) {
                case N -> new Coordinate(newHeading, new Point(point.x, point.y + step));
                case S -> new Coordinate(newHeading, new Point(point.x, point.y - step));
                case E -> new Coordinate(newHeading, new Point(point.x + step, point.y));
                case W -> new Coordinate(newHeading, new Point(point.x - step, point.y));
            };
        }

        Stream<Point> wayTo(Coordinate other) {
            return switch(other.heading){
                case N -> Stream.iterate(point, p -> new Point(p.x, p.y + 1)).skip(1).limit(other.point.y - point.y);
                case S -> Stream.iterate(point, p -> new Point(p.x, p.y - 1)).skip(1).limit(point.y - other.point.y);
                case E -> Stream.iterate(point, p -> new Point(p.x + 1, p.y)).skip(1).limit(other.point.x - point.x);
                case W -> Stream.iterate(point, p -> new Point(p.x - 1, p.y)).skip(1).limit(point.x - other.point.x);
            };
        }
    }

    @Override
    public Integer part1(Stream<String> input) {
        return Stream.of(
            input.findFirst().orElseThrow()
                .split(", ")
        ).gather(Gatherers.fold(Coordinate::new, Coordinate::move))
            .findFirst()
            .map(Coordinate::distanceFromOrigin)
            .orElseThrow();
    }

    @Override
    public Integer part2(Stream<String> input) {
        var visited = new HashSet<Point>();

        return Stream.concat(
            Stream.of(new Coordinate()),
            Stream.of(input.findFirst().orElseThrow().split(", "))
            .gather(Gatherers.scan(Coordinate::new, Coordinate::move)))
            .gather(Gatherers.windowSliding(2))
            .flatMap(pair -> pair.getFirst().wayTo(pair.getLast()))
            .filter(point -> !visited.add(point))
            .findFirst()
            .map(Point::distanceFromOrigin)
            .orElseThrow();
    }

    @Override
    public String inputClassPath() {
        return "/aoc2016/day1.txt";
    }
}
