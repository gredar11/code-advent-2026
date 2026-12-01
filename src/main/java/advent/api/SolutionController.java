package advent.api;

// TODO: HTTP endpoints. Keep it thin: no logic here, only call SolutionRunner / InputService.
//  - @RestController, @RequestMapping("/api/days")
//  - GET  /api/days                         -> list of implemented days
//  - GET  /api/days/{day}/parts/{part}      -> solve with your real input (InputService)
//  - POST /api/days/{day}/parts/{part}      -> solve with input from the request body
//         (consumes "text/plain"), handy for the example from the puzzle text
//  hint: @PathVariable, @RequestBody, constructor injection
//  try it: curl localhost:8080/api/days/1/parts/1
public class SolutionController {
}
