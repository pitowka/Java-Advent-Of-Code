package aoc2026;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Gatherers;
import java.util.stream.Stream;

interface Day5 {
    interface Command{
        Integer command(Integer in);
    }

    record ChangeDigit(Integer from, Integer to) implements Command{

        @Override
        public Integer command(Integer in) {
            return Integer.parseInt(in.toString().replace(from.toString(), to.toString()));
        }
    }

    record NumberPressed(Integer number) implements Command{
        @Override
        public Integer command(Integer in) {
            return 10 * in + number;
        }
    }

    record NumberMultiplied(Integer number) implements Command{
        @Override
        public Integer command(Integer in) {
            return in * number;
        }
    }

    record NumberDivided(Integer number) implements Command{
        @Override
        public Integer command(Integer in) {
            return in / number;
        }
    }

    record Backspace() implements Command{
        @Override
        public Integer command(Integer in) {
            return in / 10;
        }
    }

    record Oct() implements Command{
        @Override
        public Integer command(Integer in) {
            return Integer.parseInt(Integer.toOctalString(in));
        }
    }

    record MaxLength(Integer maxLength, Command command) implements Command{
        @Override
        public Integer command(Integer in) {
            return Optional.of(command.command(in))
                .filter(i -> i.toString().length() <= maxLength)
                .orElse(in)
                ;
        }
    }

    @Deprecated
    // prerobit na strom ako part2
    static Integer part1(Collection<Command> commands) {
        Stream<List<Command>> commandsStream = Stream.iterate(
                List.of(List.<Command>of()),                 // úroveň 0: prázdna variácia
                level -> level.stream()
                    .flatMap(prefix -> commands.stream()
                        .map(c -> Stream.concat(prefix.stream(), Stream.of(c)).toList()))
                    .toList())
            .skip(1)              // preskočí prázdnu variáciu
            .limit(3)     // dĺžky 1..maxLength
            .flatMap(List::stream);

        return commandsStream.map(l -> l.stream()
                .gather(Gatherers.fold(() -> 0, (a, b) -> b.command(a))).findFirst().orElseThrow())
            .collect(Collectors.toSet())
            .stream()
            .mapToInt(Integer::intValue)
            .sum()
            ;
    }

    static Integer part2(Collection<Command> commands) {
        return compute(
                commands,
                new HashSet<>(Set.of(0)),
                Set.of(0))
            .stream()
            .mapToInt(Integer::intValue)
            .sum();
    }

    static Set<Integer> compute(Collection<Command> commands, Set<Integer> tree, Set<Integer> from){
        List<Integer> values = commands.stream()
            .flatMap(c -> from.stream().map(c::command))
            .toList();

        Set<Integer> newValues = values.stream()
            .filter(v -> !tree.contains(v))
            .collect(Collectors.toSet());

        tree.addAll(newValues);

        if(!newValues.isEmpty()){
            compute(commands, tree, newValues);
        }

        return tree;
    }

    static void main() {
        // [1->9] [5] [/3] [0->1] [oct] [9] [*7] [bksp] [*9]
        Set<Command> commands = Set.of(
            new ChangeDigit(1, 9),
            new NumberPressed(5),
            new NumberDivided(3),
            new ChangeDigit(0, 1),
            new Oct(),
            new NumberPressed(9),
            new NumberMultiplied(7),
            new Backspace(),
            new NumberMultiplied(9)
        );

        IO.println(part1(commands));
        IO.println(part2(commands.stream()
            .<Command>map(c -> new MaxLength(4, c))
            .toList()));
    }
}
