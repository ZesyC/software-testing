package example;

import static java.nio.charset.StandardCharsets.UTF_8;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.Test;

class PassingScoresTest {
    @Test
    void countsBothPassingScoresIncludingTheThreshold() {
        assertEquals(2, new PassingScores().countPassingScores(50, 75));
    }

    @Test
    void mainPrintsThePassingCountForTheSample() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOutput = System.out;
        try (PrintStream testOutput = new PrintStream(output, true, UTF_8)) {
            System.setOut(testOutput);
            PassingScores.main(new String[0]);
        } finally {
            System.setOut(originalOutput);
        }

        assertEquals("2" + System.lineSeparator(), output.toString(UTF_8));
    }
}
