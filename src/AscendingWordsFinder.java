import java.util.Arrays;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.IntStream;

/**
 * Завдання 4: знайти слова, символи в яких йдуть у порядку зростання їх кодів.
 * Реалізовано за допомогою лямбда-виразів і Stream API.
 */
public final class AscendingWordsFinder {

    /** Розділові знаки на початку і в кінці слова відкидаються: "abc," -> "abc". */
    static final Function<String, String> TRIM_PUNCTUATION =
            word -> word.replaceAll("^[^\\p{L}\\p{N}]+|[^\\p{L}\\p{N}]+$", "");

    /** Кожен наступний символ має код, строго більший за попередній. */
    static final Predicate<String> IS_ASCENDING =
            word -> IntStream.range(1, word.length())
                    .allMatch(i -> word.charAt(i) > word.charAt(i - 1));

    /** Слово з одного символу не має з чим порівнювати, тому не враховується. */
    static final Predicate<String> HAS_AT_LEAST_TWO_CHARS = word -> word.length() >= 2;

    private AscendingWordsFinder() {
    }

    /**
     * Повертає масив слів (без повторів, у порядку появи в тексті),
     * символи яких розташовані за зростанням кодів.
     */
    public static String[] find(String text) {
        if (text == null || text.isBlank()) {
            return new String[0];
        }
        return Arrays.stream(text.trim().split("\\s+"))
                .map(TRIM_PUNCTUATION)
                .filter(HAS_AT_LEAST_TWO_CHARS.and(IS_ASCENDING))
                .distinct()
                .toArray(String[]::new);
    }

    /** Коди символів слова для пояснення результату: "abc" -> "a(97) < b(98) < c(99)". */
    public static String explain(String word) {
        return word.chars()
                .mapToObj(c -> (char) c + "(" + c + ")")
                .reduce((a, b) -> a + " < " + b)
                .orElse("");
    }
}
