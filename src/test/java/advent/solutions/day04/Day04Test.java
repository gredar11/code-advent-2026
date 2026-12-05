package advent.solutions.day04;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import static org.junit.jupiter.api.Assertions.assertEquals;

// Plain unit test: no Spring context, just `new Day04()`.
class Day04Test {

    private static final String EXAMPLE = """
            rgbrgbrgbr
            ?rv
            o??v???y
            ??bg?v??
            ??b?????
            ???
            """;

    private static final String EXAMPLE_PART2 = """
            rro??
            ?g
            ?g???
            ??r?????
            ??g?
            ??
            yy?v?o
            ???v
            b?g??
            ?y??v?or
            ????r?o
            ??
            ?????
            ?r??v?r
            """;

    private final Day04 day04 = new Day04();

    @Test
    void part1Example() {
        assertEquals(16, ((Number) day04.part1(EXAMPLE)).longValue());
    }

    @Test
    @Timeout(10) // fail after 10 s instead of hanging forever
    void part2Example() {
        assertEquals(16, ((Number) day04.part2(EXAMPLE_PART2)).longValue());
    }
}
