package aoc2026;

import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class Day5Test {
    @Test
    void testNumberDivided() {
        Day5.Command command = new Day5.NumberDivided(2);
        assertEquals(1, command.command(3));
    }

    @Test
    void e1(){
        // [9] [*9] [/2] [1->9] [oct] [bksp]
        assertEquals(
            4268,
            Day5.part1(
                Set.of(
                    new Day5.NumberPressed(9),
                    new Day5.NumberMultiplied(9),
                    new Day5.NumberDivided(2),
                    new Day5.ChangeDigit(1, 9),
                    new Day5.Oct(),
                    new Day5.Backspace()
                )
            ));

    }

    @Test
    void e2(){
        assertEquals(
            35332647,
            Day5.part2(
                Set.of(
                    new Day5.MaxLength(4, new Day5.NumberPressed(9)),
                    new Day5.MaxLength(4, new Day5.NumberMultiplied(9)),
                    new Day5.MaxLength(4, new Day5.NumberDivided(2)),
                    new Day5.MaxLength(4, new Day5.ChangeDigit(1, 9)),
                    new Day5.MaxLength(4, new Day5.Oct()),
                    new Day5.MaxLength(4, new Day5.Backspace())
                )
            ));

    }
}