package advent.aoc;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

// Unit test: no Spring, no network.
//  - @TempDir gives every test a fresh empty folder, deleted afterwards
//  - AocClient is a Mockito mock: it never calls adventofcode.com,
//    and we can check whether (and how often) it was called
class InputServiceTest {

    @TempDir
    Path tempDir;

    private Path inputsDir;
    private AocClient client;
    private InputService service;

    @BeforeEach
    void setUp() {
        // a subfolder that doesn't exist yet: the service must create it
        inputsDir = tempDir.resolve("inputs");
        var props = new AocProperties(2026, inputsDir.toString(), "test-session", "test-agent");
        client = mock(AocClient.class);
        service = new InputService(props, client);
    }

    @Test
    void readsCachedFileWithoutDownloading() throws IOException {
        Files.createDirectories(inputsDir);
        Files.writeString(inputsDir.resolve("day01.txt"), "1\n2\n");

        assertEquals("1\n2\n", service.getInput(1));
        verify(client, never()).getInput(1);
    }

    @Test
    void downloadsWhenFileIsMissing() {
        when(client.getInput(2)).thenReturn("downloaded\n");

        assertEquals("downloaded\n", service.getInput(2));
        verify(client).getInput(2);
    }

    @Test
    void savesDownloadedInputToZeroPaddedFile() throws IOException {
        when(client.getInput(2)).thenReturn("downloaded\n");

        service.getInput(2);

        var file = inputsDir.resolve("day02.txt");
        assertTrue(Files.exists(file), "expected " + file + " to be created");
        assertEquals("downloaded\n", Files.readString(file));
    }

    @Test
    void downloadsOnlyOnce() {
        when(client.getInput(3)).thenReturn("x\n");

        service.getInput(3);
        service.getInput(3);

        verify(client, times(1)).getInput(3);
    }

    @Test
    void twoDigitDaysUseTheirOwnFile() throws IOException {
        when(client.getInput(12)).thenReturn("twelve\n");

        service.getInput(12);

        assertTrue(Files.exists(inputsDir.resolve("day12.txt")));
    }
}
