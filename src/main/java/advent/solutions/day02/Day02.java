package advent.solutions.day02;

import advent.solutions.Solution;
import advent.utils.Parsing;
import org.springframework.stereotype.Component;

import java.util.HashMap;

@Component
public class Day02 implements Solution {
    HashMap<Character, Integer> instructions;

    Day02() {
        instructions = new HashMap<>();
        var count = 0;
        for (var ch : "roygbv".toCharArray()) {
            instructions.put(ch, count++);
        }
    }

    @Override
    public int day() {
        return 2;
    }

    @Override
    public Object part1(String input) {
        var charsList = Parsing.mapLines(input, String::toCharArray);
        var chars = charsList.getFirst();
        var distance = 0;
        var currentPos = 'r';
        for (char aChar : chars) {
            distance += findStep(currentPos, aChar);
            currentPos = aChar;
        }
        return distance;
    }

    @Override
    public Object part2(String input) {
        var charsList = Parsing.mapLines(input, String::toCharArray);
        var chars = charsList.getFirst();
        var currentPos = 'r';
        var distance = 0;
        var appearances = new HashMap<Character, Integer>();
        for (var ch : chars) {
            if (!appearances.containsKey(ch)) {
                appearances.put(ch, 1);
                continue;
            }
            var increased = appearances.get(ch) + 1;
            appearances.put(ch, increased);
        }

        while (!appearances.isEmpty()) {
            var maxNextChar = findLongestWay(currentPos, appearances);
            distance += findStep(currentPos, maxNextChar);
            distance += (appearances.get(maxNextChar) - 1) * this.instructions.size();
            appearances.remove(maxNextChar);
            currentPos = maxNextChar;
        }

        return distance;
    }

    int findStep(Character from, Character to) {
        var fromPos = instructions.get(from);
        var toPos = instructions.get(to);
        if (toPos > fromPos) {
            return toPos - fromPos;
        }
        if (fromPos.equals(toPos)) {
            return instructions.size();
        }
        return instructions.size() - fromPos + toPos;
    }

    Character findLongestWay(Character from, HashMap<Character, Integer> chars) {
        Character to = null;
        var distance = 0;
        for (var entry : chars.entrySet()) {
            var newDist = findStep(from, entry.getKey());
            if (newDist > distance) {
                distance = newDist;
                to = entry.getKey();
            }
        }
        return to;
    }
}
