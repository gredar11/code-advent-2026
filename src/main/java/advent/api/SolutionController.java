package advent.api;

import advent.solutions.DayNotFoundException;
import advent.solutions.PartNotFoundException;
import advent.solutions.SolutionRunner;
import org.jspecify.annotations.NonNull;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.SortedSet;

// TODO: GET /api/days/{day}/parts/{part} should solve with your real input from InputService
//  (it passes "" for now).
@RestController
@RequestMapping("/api")
public class SolutionController {
    private final SolutionRunner runner;

    SolutionController(SolutionRunner runner) {
        this.runner = runner;
    }

    @GetMapping("/ping")
    public String ping() {
        return "pong";
    }

    @GetMapping("/days/{day}/parts/{part}")
    public Result partInfo(@PathVariable int day, @PathVariable int part) {
        return getResult(day, part, "");
    }


    @GetMapping("/days")
    public SortedSet<Integer> listDays() {
        return this.runner.listDays();
    }

    @PostMapping(value = "/days/{day}/parts/{part}", consumes = {"text/plain"})
    public Result solvePuzzle(@PathVariable int day, @PathVariable int part, @RequestBody String input) {
        return getResult(day, part, input);
    }

    private @NonNull Result getResult(int day, int part, String input) {
        var start = System.nanoTime();
        try {
            var result = this.runner.run(day, part, input);
            var elapsedMs = (System.nanoTime() - start) / Math.pow(10, 6);
            return new Result(day, part, String.valueOf(result), elapsedMs);
        } catch (DayNotFoundException ex) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "day not found", ex);
        } catch (PartNotFoundException ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "part is not correct", ex);
        } catch (Exception ex) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "internal error", ex);
        }
    }
}

record Result(int day, int part, String answer, double millis) {
}