package kinetic.ui;

import java.util.Scanner;
import java.util.function.DoublePredicate;
import java.util.function.Function;
import java.util.function.IntPredicate;
import java.util.function.Predicate;

public class ConsoleInputReader {
    private final Scanner scanner;
    private final ConsolePrinter printer;

    public ConsoleInputReader(Scanner scanner, ConsolePrinter printer) {
        this.scanner = scanner;
        this.printer = printer;
    }

    public String readLine(String prompt, Predicate<String> isValid, String errorMessage) {
        return readValue(prompt, String::trim, isValid, errorMessage);
    }

    public int readInt(String prompt, IntPredicate isValid, String errorMessage) {
        return readValue(prompt, Integer::parseInt, isValid::test, errorMessage);
    }

    public double readDouble(String prompt, DoublePredicate isValid, String errorMessage) {
        return readValue(prompt, this::parseDouble, value -> Double.isFinite(value) && isValid.test(value), errorMessage);
    }

    public int readChoice(String prompt, int min, int max) {
        return readInt(prompt, value -> value >= min && value <= max,
                "Введите число от " + min + " до " + max);
    }

    private <T> T readValue(String prompt, Function<String, T> parser, Predicate<T> isValid, String errorMessage) {
        while (true) {
            printer.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                T value = parser.apply(input);
                if (isValid.test(value)) {
                    return value;
                }
            } catch (NumberFormatException e) {
                printer.printError("введено не число");
                continue;
            }
            printer.printError(errorMessage);
        }
    }

    private double parseDouble(String input) {
        return Double.parseDouble(input.replace(',', '.'));
    }
}
