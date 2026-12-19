# Lambda: слова з символами за зростанням кодів

Консольна програма на Java для Task 7 (Lambda), Simple Task, завдання 4: знайти слова, символи в яких ідуть у порядку зростання їх кодів. На вхід подається рядок зі словами, на виході — масив `String`.

## Як працює

Розв'язок побудовано на лямбда-виразах і Stream API:

```text
Arrays.stream(text.trim().split("\\s+"))     // слова між пробілами та іншими white space
      .map(TRIM_PUNCTUATION)                  // "abc," -> "abc"
      .filter(HAS_AT_LEAST_TWO_CHARS.and(IS_ASCENDING))
      .distinct()                             // без повторів
      .toArray(String[]::new);
```

- `IS_ASCENDING` — `Predicate<String>`: кожен наступний символ має код, **строго** більший за попередній (`IntStream.range(...).allMatch(...)`).
- `TRIM_PUNCTUATION` — `Function<String, String>`: відкидає розділові знаки на початку й у кінці слова.
- `HAS_AT_LEAST_TWO_CHARS` — слово з одного символу не має з чим порівнювати, тому не враховується.

Порівнюються саме коди символів, тому велика літера (`B` = 66) менша за будь-яку малу (`a` = 97): слово `Begin` підходить, а `aBc` ні.

## Структура проєкту

```text
src/
├── AscendingWordsFinder.java — пошук слів (лямбди і Stream API)
└── Main.java                 — введення рядка з клавіатури і вивід результату
```

## Запуск

Потрібна Java 17 або новіша. В IntelliJ IDEA: відкрити `Main.java` і натиснути ▶ біля `main`.

- введіть рядок зі словами — програма виведе результат;
- порожній рядок (просто Enter) — показати вбудований приклад;
- `exit` — вихід.

## Приклад роботи

```text
Введіть рядок зі словами: The quick brown fox, almost certainly, knows how to dig!
Результат: [fox, almost, how]
  fox: f(102) < o(111) < x(120)
  almost: a(97) < l(108) < m(109) < o(111) < s(115) < t(116)
  how: h(104) < o(111) < w(119)
```
