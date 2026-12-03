package advent.utils;

import java.util.List;
import java.util.function.Function;

// TODO: more helpers, add them as puzzles need them:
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

    public static char[][] charGrid(String input) {
        var lines = lines(input).stream().filter(x -> !x.isBlank()).toList();
        char[][] grid = new char[lines.size()][];
        for (int i = 0; i < lines.size(); i++) {
            grid[i] = lines.get(i).toCharArray();
        }
        return grid;
    }
}
