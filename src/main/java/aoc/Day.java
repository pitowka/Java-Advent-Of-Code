package aoc;

import java.util.stream.Stream;

public interface Day {
    default void main() {
        IO.println(part1(input()));
        IO.println(part2(input()));
    }

    String part1(Stream<String> input);
    String part2(Stream<String> input);

    Stream<String> input();
}
