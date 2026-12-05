package aoc2026;

import aoc.Day;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Gatherers;
import java.util.stream.IntStream;
import java.util.stream.Stream;

class Day4 implements Day {
    record BarCode(String code) {
        Integer shortestInstr(){
            return IntStream.range(1, code.length() + 1).boxed()
                .map(this::chunks)
                .filter(this::allEqual)
                .findFirst()
                .map(List::getFirst)
                .map(String::length)
                .orElseThrow();
        }

        public List<String> chunks(Integer length){
            return code.chars().boxed()
                .map(Character::toString)
                .gather(Gatherers.windowFixed(length))
                .map(Collection::stream)
                .map(s -> s.collect(Collectors.joining()))
                .toList();
        }

        public boolean allEqual(List<String> chunks){
            record Stats(Map<Integer, Set<Character>> stats){
                Stats with(Stats other){
                    return new Stats(
                        Stream.concat(stats.entrySet().stream(), other.stats.entrySet().stream())
                            .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, Stats::union))
                    );
                }

                private static Set<Character> union(Set<Character> a, Set<Character> b){
                    return Stream.concat(a.stream(), b.stream()).collect(Collectors.toSet());
                }

                boolean allOk(){
                    return stats.values().stream()
                        .allMatch(s -> s.size() == 1 || s.size() == 2 && s.contains('?'));
                }
            }

            record CharsAt(String chunk){
                Stats stats(){
                    return new Stats(
                        IntStream.range(0, chunk.length()).boxed()
                        .collect(Collectors.toMap(Function.identity(), c -> Set.of(chunk.charAt(c)))));
                }
            }

            return chunks.stream()
                .map(CharsAt::new)
                .map(CharsAt::stats)
                .reduce(Stats::with)
                .map(Stats::allOk)
                .orElseThrow()
                ;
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
