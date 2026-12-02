package advent.aoc;

import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;

@Service
public class InputService {
    private final AocClient client;
    private final Path inputDir;

    InputService(AocProperties props, AocClient client) {
        this.client = client;
        this.inputDir = Path.of(props.inputsDir());
    }

    public String getInput(int day) {
        var file = inputDir.resolve("day%02d.txt".formatted(day));
        try {
            if (Files.exists(file)) {
                return Files.readString(file);
            }
            var input = client.getInput(day);
            Files.createDirectories(file.getParent());
            Files.writeString(file, input);
            return input;
        } catch (IOException e) {
            // checked -> unchecked, so callers don't have to declare "throws IOException"
            throw new UncheckedIOException("can't read or save " + file, e);
        }
    }
}
