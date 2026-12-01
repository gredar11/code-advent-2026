package advent.aoc;

// TODO: returns the input for a day, downloading it only once.
//  - @Service, inject AocProperties and AocClient
//  - method: String getInput(int day)
//      1. file = inputsDir/dayNN.txt (hint: "day%02d.txt".formatted(day))
//      2. if the file exists -> read it (Files.readString)
//      3. otherwise -> AocClient.downloadInput(day), create the folder, save the file, return it
public class InputService {
}
