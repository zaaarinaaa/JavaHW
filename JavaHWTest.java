import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/** Runs every tests/inputNN.txt and compares the result with tests/outputNN.txt. */
public class JavaHWTest {

    static String readText(Path path) throws IOException {
        return new String(Files.readAllBytes(path), StandardCharsets.UTF_8).trim();
    }

    public static void main(String[] args) throws IOException {
        int passed = 0;
        int total = 0;
        for (int i = 1; Files.exists(testFile("input", i)); i++) {
            total++;
            String actual = JavaHW.processInput(readText(testFile("input", i)));
            String expected = readText(testFile("output", i));
            boolean ok = actual.equals(expected);
            if (ok) {
                passed++;
            }
            System.out.println("Test " + i + ": " + (ok ? "PASS" : "FAIL"));
        }
        System.out.println("Passed " + passed + " of " + total);
        if (total == 0 || passed != total) {
            System.exit(1);
        }
    }

    static Path testFile(String kind, int number) {
        return Paths.get("tests", String.format("%s%02d.txt", kind, number));
    }
}
