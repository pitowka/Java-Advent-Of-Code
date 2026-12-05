package aoc2026;

import java.util.List;
import java.util.Set;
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

    static Integer part1(Set<Command> commands) {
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

    static Integer part2(Set<Command> commands) {
        Stream<List<Command>> commandsStream = Stream.iterate(
                List.of(List.<Command>of()),                 // úroveň 0: prázdna variácia
                level -> level.stream()
                    .flatMap(prefix -> commands.stream()
                        .map(c -> Stream.concat(prefix.stream(), Stream.of(c)).toList()))
                    .toList())
            .skip(1)              // preskočí prázdnu variáciu
            .limit(5)     // dĺžky 1..maxLength
            .flatMap(List::stream);

        return commandsStream.map(l -> l.stream()
                .gather(Gatherers.fold(() -> 0, (a, b) -> b.command(a))).findFirst().orElseThrow())
            .collect(Collectors.toSet())
            .stream()
            .mapToInt(Integer::intValue)
            .sum()
            ;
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
        IO.println(part2(commands));
    }
}
