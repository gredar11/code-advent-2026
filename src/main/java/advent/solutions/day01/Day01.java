package advent.solutions.day01;

import advent.solutions.Solution;
import advent.utils.Parsing;
import org.springframework.stereotype.Component;

import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;

// TODO: day 1.
//  - implement Solution, annotate with @Component (that's all it takes to register it)
//  - day() returns 1
//  - solve part1 / part2 using helpers from advent.utils
//  - day-specific data types go here as records, next to this class
@Component
public class Day01 implements Solution {
    @Override
    public int day() {
        return 1;
    }

    @Override
    public Object part1(String input) {
        return commonItems(input, Comparator.reverseOrder());
    }


    @Override
    public Object part2(String input) {
        return commonItems(input, Comparator.naturalOrder());
    }

    private Object commonItems(String input, Comparator<Integer> comparator) {
        var numbers = Parsing.mapLines(input, Integer::parseInt);
        var sortedAppearance = new TreeMap<Integer, Integer>(Integer::compareTo);
        for (var num : numbers) {
            if (!sortedAppearance.containsKey(num)) {
                sortedAppearance.put(num, 1);
                continue;
            }
            var counter = sortedAppearance.get(num);
            sortedAppearance.put(num, ++counter);
        }
        return sortedAppearance.entrySet().stream()
                .sorted(Map.Entry.comparingByValue(comparator))
                .limit(3).mapToLong(Map.Entry::getKey)
                .reduce(1, (x, y) -> x * y);
    }

}
