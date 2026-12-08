package advent.solutions.day05;

import advent.solutions.Solution;
import com.google.common.collect.Lists;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class Day05 implements Solution {

    private static int pressButton(int in, String button) {
        switch (button) {
            case "oct":
                return Integer.parseInt(Integer.toOctalString(in));
            case "bksp":
                return in / 10;
        }

        if (button.indexOf('*') == 0) {
            var operand = Integer.parseInt(button.substring(1));
            return in * operand;
        }

        if (button.indexOf('/') == 0) {
            var operand = Integer.parseInt(button.substring(1));
            return in / operand;
        }

        if (button.indexOf("->") > 0) {
            return Integer.parseInt(Integer.toString(in).replace(button.charAt(0), button.charAt(3)));
        }

        return in * 10 + Integer.parseInt(button);
    }

    private static int pressButtonWithLimit(int in, String button) {
        var res = pressButton(in, button);
        return res >= 10000 ? in : res;
    }

    private static int countNumbers(List<String> buttons) {
        var results = new HashSet<Integer>();
        var met = new HashSet<KeyValue>();
        var queue = new LinkedList<KeyValue>();
        for (var button : buttons) {
            queue.push(new KeyValue(0, button));
        }

        while (!queue.isEmpty()) {
            var kvp = queue.poll();
            var newNum = pressButtonWithLimit(kvp.num(), kvp.button());
            if (results.contains(newNum)) {
                continue;
            }
            for (var button : buttons) {
                var combo = new KeyValue(newNum, button);
                if (met.contains(combo)) {
                    continue;
                }
                queue.push(combo);
            }
            results.add(newNum);
            met.add(new KeyValue(kvp.num(), kvp.button()));
        }
        return results.stream().mapToInt(Integer::intValue).sum();
    }

    @Override
    public int day() {
        return 5;
    }

    @Override
    public Object part1(String input) {
        var buttons = Arrays.stream(input.trim().split(" "))
                .map(s -> s.substring(1, s.length() - 1))
                .toList();

        var hMap = new HashSet<Integer>();

        for (int i = 1; i <= 3; i++) {
            var products = Lists.cartesianProduct(Collections.nCopies(i, buttons));
            for (var instruction : products) {
                var start = 0;
                for (var button : instruction) {
                    start = pressButton(start, button);
                }
                hMap.add(start);
            }
        }

        return hMap.stream().mapToInt(Integer::intValue).sum();

    }

    // solved with thanks to https://notes.hamatti.org/technology/advent-of-code/2026/day-5
    @Override
    public Object part2(String input) {
        var buttons = Arrays.stream(input.trim().split(" "))
                .map(s -> s.substring(1, s.length() - 1))
                .toList();

        return countNumbers(buttons);
    }
}

record KeyValue(int num, String button) {
}

