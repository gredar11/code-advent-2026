package advent.utils;

import java.util.List;
import java.util.function.Function;

// TODO: static helpers for turning input text into data (final class, private constructor).
//  Ideas, add them as puzzles need them:
//  - List<String> lines(String input)
//  - List<String> blocks(String input)         -> parts separated by an empty line
//  - long[] / List<Long> numbers(String line)  -> all integers in a line, incl. negative (regex -?\d+)
//  - char[][] charGrid(String input)
public final class Parsing {

    private Parsing() {
    }

    public static List<String> lines(String input) {
        return input.lines().toList();
    }

    public static <T> List<T> mapLines(String input, Function<String, T> converter) {
        return lines(input).stream().map(converter).toList();
    }
}
