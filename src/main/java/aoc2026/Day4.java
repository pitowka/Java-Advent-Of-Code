package aoc2026;

import aoc.Day;

import java.util.List;
import java.util.stream.Gatherers;
import java.util.stream.IntStream;
import java.util.stream.Stream;


// prepisat to na delenie po 1, po 2 a atd.
// a pouzit Gatherers windowFixed
// a napisat metodu, ktora porovna vsetky chunky ci su rovnake, resp. ze na danom indexe je len rovnake pismeno alebo ?

class Day4 implements Day {
    interface Generator{
        List<String> BASE = List.of("r", "o", "y", "g", "b", "v");

        static Stream<String> instructions(int maxLength){
            return IntStream.rangeClosed(1, maxLength).boxed()
                .flatMap(Generator::variations);
        }

        private static Stream<String> variations(int length){
            if (length == 0) {
                return Stream.of("");
            }
            return variations(length - 1)
                .flatMap(prefix -> BASE.stream().map(c -> prefix + c));
        }
    }

    record BarCode(String code) {
        boolean isValid(String instr){
            String modInstr = modifiedInstr(instr);

            return IntStream.range(0, code.length())
                .allMatch(idx -> code.charAt(idx) == '?' || code.charAt(idx) == modInstr.charAt(idx));
        }

        public String modifiedInstr(String instr){
            return Stream.generate(() -> instr)
                .gather(Gatherers.scan(() -> "", (s1, s2) -> s1 + s2))
                .dropWhile(s -> s.length() < code.length())
                .findFirst()
                .map(s -> s.substring(0, code.length()))
                .orElseThrow();
        }

        public String shortestInstr(){
            return Generator.instructions(code.length())
                .filter(this::isValid)
                .findFirst()
                .orElseThrow();
        }
    }
    
    @Override
    public Integer part1(Stream<String> input) {
        return input.map(BarCode::new)
            .map(BarCode::shortestInstr)
            .mapToInt(String::length)
            .sum()
            ;
    }

    @Override
    public Integer part2(Stream<String> input) {
        return 0;
    }

    @Override
    public String inputClassPath() {
        return "/aoc2026/day4.txt";
    }
}
