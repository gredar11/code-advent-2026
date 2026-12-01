package advent.solutions.day01;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

// Plain unit test: no Spring context, just `new Day01()`.
class Day01Test {

    // The example from the puzzle text.
    private static final String EXAMPLE = """
            57
            57
            55
            57
            76
            78
            57
            45
            43
            78
            43
            76
            43
            78
            57
            45
            57
            76
            43
            43
            76
            """;

    private final Day01 day01 = new Day01();

    @Test
    void part1Example() {
        // most common ids: 57 (6 times), 43 (5), 76 (4) -> 57 * 43 * 76
        assertEquals(186276L, day01.part1(EXAMPLE));
    }

    // TODO: when part 2 opens, add part2Example() with the answer from the puzzle text.
}
