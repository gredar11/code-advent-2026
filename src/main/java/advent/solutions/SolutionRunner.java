package advent.solutions;

import advent.aoc.InputService;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class SolutionRunner {
    private final Map<Integer, Solution> solutionsMap;
    private final InputService inputService;

    SolutionRunner(List<Solution> solutions, InputService inputService) {
        this.solutionsMap = new HashMap<>();
        this.inputService = inputService;
        for (var sol : solutions) {
            if (this.solutionsMap.containsKey(sol.day())) {
                throw new IllegalArgumentException("%d is already added!".formatted(sol.day()));
            }
            solutionsMap.put(sol.day(), sol);
        }
    }

    public Object run(int day, int part, String input) {
        if (!this.solutionsMap.containsKey(day)) {
            throw new DayNotFoundException();
        }
        if (input.isBlank()) {
            input = inputService.getInput(day);
        }
        var solution = this.solutionsMap.get(day);
        return switch (part) {
            case 1 -> solution.part1(input);
            case 2 -> solution.part2(input);
            default -> throw new PartNotFoundException();
        };
    }

    public SortedSet<Integer> listDays() {
        return new TreeSet<>(this.solutionsMap.keySet());
    }
}

