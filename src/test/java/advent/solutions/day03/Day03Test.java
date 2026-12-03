package advent.solutions.day03;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

// Plain unit test: no Spring context, just `new Day03()`.
class Day03Test {

    private static final String EXAMPLE = """
            #######
            #######
            #######
            #######
            #######
            #######
            #######
            """;

    private static final int EXPECTED_PART2 = 196;

    private final Day03 day03 = new Day03();

    @Test
    void part2Example() {
        assertEquals(EXPECTED_PART2, day03.part2(EXAMPLE));
    }
}
