package advent.solutions.day05;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import static org.junit.jupiter.api.Assertions.assertEquals;

// Plain unit test: no Spring context, just `new Day05()`.
class Day05Test {

    private static final String EXAMPLE = """
            [9] [*9] [/2] [1->9] [oct] [bksp]
            """;

    private final Day05 day05 = new Day05();

    @Test
    @Timeout(10) // fail after 10 s instead of hanging forever
    void part1Example() {
        assertEquals(4268, ((Number) day05.part1(EXAMPLE)).longValue());
    }

    @Test
//    @Timeout(10)
    void part2Example() {
        assertEquals(35332647, ((Number) day05.part2(EXAMPLE)).longValue());
    }
}
