import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Scanner;

/**
 * Консольна програма до Task 7 (Lambda), завдання 4.
 * Користувач вводить рядок зі словами, програма виводить слова,
 * символи яких ідуть у порядку зростання їх кодів.
 */
public class Main {
    private static final Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);
    private static final PrintStream out = new PrintStream(System.out, true, StandardCharsets.UTF_8);

    private static final String DEMO_TEXT =
            "abc almost below hello first ghost act, Begin dog bee aBc 12 147 абв гав ой";

    public static void main(String[] args) {
        out.println("Слова, символи в яких ідуть у порядку зростання кодів");
        out.println("Порожній рядок — показати приклад, \"exit\" — вихід.");
        while (true) {
            out.print("\nВведіть рядок зі словами: ");
            if (!scanner.hasNextLine()) {
                return;
            }
            String text = scanner.nextLine();
            if (text.trim().equalsIgnoreCase("exit")) {
                out.println("До побачення!");
                return;
            }
            if (text.isBlank()) {
                text = DEMO_TEXT;
                out.println("Приклад: " + text);
            }
            String[] result = AscendingWordsFinder.find(text);
            out.println("Результат: " + Arrays.toString(result));
            if (result.length == 0) {
                out.println("Таких слів немає.");
            }
            Arrays.stream(result)
                    .forEach(word -> out.println("  " + word + ": " + AscendingWordsFinder.explain(word)));
        }
    }
}
