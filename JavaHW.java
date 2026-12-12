import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/** Number to Text Converter: converts 0..1000000 into Kyrgyz words. */
public class JavaHW {

    static final int MIN_VALUE = 0;
    static final int MAX_VALUE = 1_000_000;

    private static final String[] UNITS = {
        "", "бир", "эки", "үч", "төрт", "беш", "алты", "жети", "сегиз", "тогуз"
    };

    private static final String[] TENS = {
        "", "он", "жыйырма", "отуз", "кырк", "элүү",
        "алтымыш", "жетимиш", "сексен", "токсон"
    };

    /** 0..9 (zero gives an empty string, because it is silent inside larger numbers). */
    static String convertDigit(int n) {
        return UNITS[n];
    }

    /** 0..99 */
    static String convertTens(int n) {
        return joinWords(TENS[n / 10], convertDigit(n % 10));
    }

    /** 0..999. In Kyrgyz 100 is "жүз", not "бир жүз". */
    static String convertHundreds(int n) {
        int hundreds = n / 100;
        String head = "";
        if (hundreds > 0) {
            head = joinWords(hundreds == 1 ? "" : convertDigit(hundreds), "жүз");
        }
        return joinWords(head, convertTens(n % 100));
    }

    /** 0..999999. 1000 is "миң", not "бир миң". */
    static String convertThousands(int n) {
        int thousands = n / 1000;
        String head = "";
        if (thousands > 0) {
            head = joinWords(thousands == 1 ? "" : convertHundreds(thousands), "миң");
        }
        return joinWords(head, convertHundreds(n % 1000));
    }

    /** Main conversion for the whole supported range. */
    static String convert(int n) {
        if (!isInRange(n)) {
            throw new IllegalArgumentException("Number must be from 0 to 1000000");
        }
        if (n == 0) {
            return "нөл";
        }
        if (n == MAX_VALUE) {
            return "бир миллион";
        }
        return convertThousands(n);
    }

    /** Joins two parts with a space and skips empty parts. */
    static String joinWords(String left, String right) {
        if (left.isEmpty()) {
            return right;
        }
        if (right.isEmpty()) {
            return left;
        }
        return left + " " + right;
    }

    static boolean isInRange(long n) {
        return n >= MIN_VALUE && n <= MAX_VALUE;
    }

    /** True for an optional minus sign followed by digits. */
    static boolean isNumber(String text) {
        return text.matches("-?[0-9]+");
    }

    /** Turns one line of user input into the result or an error message. */
    static String processInput(String line) {
        String text = line.trim();
        if (!isNumber(text)) {
            return "Error: please enter a whole number";
        }
        // Very long input would not fit into long, so it is rejected by length.
        if (text.length() > 18 || !isInRange(Long.parseLong(text))) {
            return "Error: number must be from 0 to 1000000";
        }
        return convert(Integer.parseInt(text));
    }

    static boolean isExitCommand(String line) {
        return line.trim().equalsIgnoreCase("exit");
    }

    /** Reads numbers until "exit" or end of input. */
    static void run(Scanner scanner, PrintStream out) {
        out.println("Enter a number from 0 to 1000000 (or 'exit'):");
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            if (isExitCommand(line)) {
                break;
            }
            out.println(processInput(line));
        }
    }

    /** Converts every line of the input file and writes the results to the output file. */
    static void processFile(Path input, Path output) throws IOException {
        List<String> results = new ArrayList<>();
        for (String line : Files.readAllLines(input, StandardCharsets.UTF_8)) {
            // Some Windows editors put an invisible BOM mark at the start of a file.
            results.add(processInput(line.replace("\uFEFF", "")));
        }
        Files.write(output, results, StandardCharsets.UTF_8);
    }

    /** No arguments: console mode. Two arguments: input file and output file. */
    public static void main(String[] args) throws IOException {
        PrintStream out = new PrintStream(System.out, true, "UTF-8");
        if (args.length == 0) {
            run(new Scanner(System.in, "UTF-8"), out);
        } else if (args.length == 2) {
            try {
                processFile(Paths.get(args[0]), Paths.get(args[1]));
                out.println("Result saved to " + args[1]);
            } catch (IOException e) {
                out.println("Error: cannot read or write the file: " + e.getMessage());
            }
        } else {
            out.println("Usage: java JavaHW [input.txt output.txt]");
        }
    }
}
