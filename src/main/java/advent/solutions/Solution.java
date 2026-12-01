package advent.solutions;

// TODO: the contract every day implements. Make it an interface with:
//  - int day()
//  - Object part1(String input)
//  - Object part2(String input)
//  Returning Object lets an answer be a number or a string.
public interface Solution {
    public int day();

    Object part1(String input);

    Object part2(String input);
}
