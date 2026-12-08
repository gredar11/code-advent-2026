package advent.solutions.day06;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import static org.junit.jupiter.api.Assertions.assertEquals;

// Plain unit test: no Spring context, just `new Day06()`.
class Day06Test {

    private static final String EXAMPLE = """
            7-8
            6-9,8
            1-4,6
            5-7,6,2
            9-2,4
            3-1
            8-3
            """;

    private final Day06 day06 = new Day06();

    @Test
    @Timeout(10) // fail after 10 s instead of hanging forever
    void part1Example() {
        assertEquals(6, ((Number) day06.part1(EXAMPLE)).longValue());
    }
}
