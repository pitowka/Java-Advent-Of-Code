package aoc;

import java.util.stream.Stream;

public interface Day {
    default void main() {
        IO.println(part1(input()));
        IO.println(part2(input()));
    }

    Integer part1(Stream<String> input);
    Integer part2(Stream<String> input);

    String inputClassPath();
    default Stream<String> input(){
        return ResourceLines.lines(inputClassPath());
    }
}
