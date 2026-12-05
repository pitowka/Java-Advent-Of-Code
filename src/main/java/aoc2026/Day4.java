package aoc2026;

import aoc.Day;

import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

class Day4 implements Day {
    record BarCode(String code) {
        Integer shortestInstr(){
            return IntStream.rangeClosed(1, code.length())
                .filter(this::hasPeriod)
                .findFirst()
                .orElseThrow();
        }

        // na kazdej pozicii mod length smie byt najviac jedno pismeno (okrem '?')
        private boolean hasPeriod(int length){
            char[] pattern = new char[length];
            Arrays.fill(pattern, '?');

            for (int i = 0; i < code.length(); i++) {
                char c = code.charAt(i);
                if (c == '?') {
                    continue;
                }
                char expected = pattern[i % length];
                if (expected == '?') {
                    pattern[i % length] = c;
                } else if (expected != c) {
                    return false;
                }
            }
            return true;
        }
    }

    @Override
    public Integer part1(Stream<String> input) {
        return input.map(BarCode::new)
            .mapToInt(BarCode::shortestInstr)
            .sum();
    }

    @Override
    public Integer part2(Stream<String> input) {
        return new BarCode(input.collect(Collectors.joining()))
            .shortestInstr();
    }

    @Override
    public String inputClassPath() {
        return "/aoc2026/day4.txt";
    }
}
