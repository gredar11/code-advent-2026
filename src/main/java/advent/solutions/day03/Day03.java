package advent.solutions.day03;

import advent.solutions.Solution;
import advent.utils.Parsing;
import org.springframework.stereotype.Service;

@Service
public class Day03 implements Solution {
    final char tree = '#';
    Point[][] rotationGrid = {
            {new Point(1, 0), new Point(0, -1)},
            {new Point(0, 1), new Point(-1, 0)}
    };

    @Override
    public int day() {
        return 3;
    }

    @Override
    public Object part1(String input) {
        var grid = Parsing.charGrid(input);
        var quads = 0;
        for (int i = 0; i < grid.length - 1; i++) {
            for (int j = 0; j < grid[0].length - 1; j++) {
                quads += countQuads(grid, i, j, false);
            }
        }
        return quads;
    }

    @Override
    public Object part2(String input) {
        var grid = Parsing.charGrid(input);
        var quads = 0;
        for (int i = 0; i < grid.length - 1; i++) {
            for (int j = 0; j < grid[0].length - 1; j++) {
                quads += countQuads(grid, i, j, true);
            }
        }
        return quads;
    }

    int countQuads(char[][] grid, int x, int y, boolean rotate) {
        var maxSide = Math.min(grid.length - x, grid[0].length - y);
        var quads = 0;
        for (int i = 2; i <= maxSide; i++) {
            var rotationDegree = rotate ? i - 1 : 1;
            for (int j = 0; j < rotationDegree; j++) {
                if (isQuad(grid, x, y, i, j)) {
                    quads++;
                }
            }
        }
        return quads;
    }

    boolean isQuad(char[][] grid, int x, int y, int size, int rotation) {
        if (grid.length - x < size) {
            return false;
        }

        if (grid[0].length - y < size) {
            return false;
        }

        for (int i = 0; i <= 1; i++) {
            for (int j = 0; j <= 1; j++) {
                var dx = rotationGrid[i][j].x() * rotation + i * (size - 1);
                var dy = rotationGrid[i][j].y() * rotation + j * (size - 1);
                if (grid[x + dx][y + dy] != tree) {
                    return false;
                }
            }
        }
        return true;
    }
}

record Point(int x, int y) {
}