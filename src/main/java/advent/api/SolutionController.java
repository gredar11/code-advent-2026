package advent.api;

import advent.solutions.DayNotFoundException;
import advent.solutions.PartNotFoundException;
import advent.solutions.SolutionRunner;
import org.jspecify.annotations.NonNull;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.SortedSet;

// TODO: HTTP endpoints. Keep it thin: no logic here, only call SolutionRunner / InputService.
//  - @RestController, @RequestMapping("/api/days")
//  - GET  /api/days                         -> list of implemented days
//  - GET  /api/days/{day}/parts/{part}      -> solve with your real input (InputService)
//  - POST /api/days/{day}/parts/{part}      -> solve with input from the request body
//         (consumes "text/plain"), handy for the example from the puzzle text
//  hint: @PathVariable, @RequestBody, constructor injection
//  try it: curl localhost:8080/api/days/1/parts/1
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