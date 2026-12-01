package advent.aoc;

// TODO: downloads puzzle inputs from adventofcode.com (HTTP only, no caching here).
//  - make it a Spring bean (@Component), inject AocProperties via the constructor
//  - build a RestClient (inject RestClient.Builder) with base URL https://adventofcode.com
//    and a "User-Agent" header
//  - method: String downloadInput(int day)
//      GET /{year}/day/{day}/input with header "Cookie: session=<your session>"
//  - fail with a clear message if the session is missing
//  - handle HTTP errors (puzzle not unlocked yet, expired session)
public class AocClient {
}
