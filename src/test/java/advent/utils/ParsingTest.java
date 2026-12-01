package advent.utils;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ParsingTest {

    @Test
    void linesSplitsUnixLineEndings() {
        assertEquals(List.of("a", "b"), Parsing.lines("a\nb"));
    }

    @Test
    void linesSplitsWindowsLineEndings() {
        assertEquals(List.of("a", "b"), Parsing.lines("a\r\nb"));
    }

    @Test
    void linesIgnoresTrailingNewline() {
        // AoC inputs end with "\n"; it must not create an empty last line
        assertEquals(List.of("a", "b"), Parsing.lines("a\nb\n"));
    }

    @Test
    void linesKeepsEmptyLinesInTheMiddle() {
        // blocks separated by an empty line must survive
        assertEquals(List.of("a", "", "b"), Parsing.lines("a\n\nb"));
    }

    @Test
    void linesOfEmptyInputIsEmpty() {
        assertEquals(List.of(), Parsing.lines(""));
    }

    @Test
    void mapLinesConvertsEachLine() {
        assertEquals(List.of(1, 2, -3), Parsing.mapLines("1\n2\n-3\n", Integer::parseInt));
    }
}
