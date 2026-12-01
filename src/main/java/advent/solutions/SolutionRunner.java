package advent.solutions;

// TODO: finds the solution for a day and runs it.
//  - @Service
//  - constructor takes List<Solution>: Spring injects every bean implementing Solution
//  - build a Map<Integer, Solution> by day (error if two solutions have the same day)
//  - List<Integer> days(): which days are implemented
//  - Result run(int day, int part, String input):
//      * unknown day -> 404, part not 1/2 -> 400 (hint: ResponseStatusException)
//      * strip the trailing newline from the input
//      * measure time with System.nanoTime()
//  - Result: a record (day, part, answer, millis) that Spring turns into JSON
public class SolutionRunner {
}
