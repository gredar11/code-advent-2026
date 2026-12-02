package advent.solutions.day02;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

// Plain unit test: no Spring context, just `new Day02()`.
// Tip: put a breakpoint in Day02.part2 and run this test with Debug (the bug icon next to the method).
class Day02Test {

    private static final String EXAMPLE = "vrvbvg\n";

    private final Day02 day02 = new Day02();

    @Test
    void part2Example() {
        assertEquals(33, day02.part2(EXAMPLE));
    }
}
