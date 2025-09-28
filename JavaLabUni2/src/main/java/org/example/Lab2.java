package org.example;


/**
 * Лабораторна робота №2
 * Завдання: Знайти таке слово в першому реченні заданого тексту,
 * якого немає в жодному з наступних речень.
 * Тип даних: StringBuffer
 *
 */
public class Lab2 {

    /**
     * Головний виконавчий метод програми
     * @param args аргументи командного рядка
     */
    public static void main(String[] args) {
        try {
            // Ініціалізація тестових даних
            String inputText = "Це перше речення з унікальними словами. " +
                    "Друге речення містить загальні слова. " +
                    "Третє речення також має загальні елементи.";


            StringBuffer textBuffer = new StringBuffer(inputText);


            StringBuffer result = findUniqueWord(textBuffer);


            if (!result.isEmpty()) {
                System.out.println("Унікальне слово з першого речення: " + result);
            } else {
                System.out.println("Унікальних слів у першому реченні не знайдено.");
            }

        } catch (IllegalArgumentException e) {
            System.err.println("Помилка вхідних даних: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Несподівана помилка: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Знаходить слово з першого речення, якого немає в наступних реченнях
     * @param text текст для обробки у форматі StringBuffer
     * @return унікальне слово або порожній StringBuffer, якщо такого немає
     * @throws IllegalArgumentException якщо текст null або порожній
     */
    private static StringBuffer findUniqueWord(StringBuffer text) {
        if (text == null || text.isEmpty()) {
            throw new IllegalArgumentException("Текст не може бути null або порожнім");
        }

        try {
            // Розділяємо текст на речення за крапками
            StringBuffer[] sentences = splitIntoSentences(text);

            if (sentences.length < 2) {
                throw new IllegalArgumentException("Текст повинен містити принаймні два речення");
            }

            // Отримуємо слова з першого речення
            StringBuffer[] firstSentenceWords = extractWords(sentences[0]);

            // Перевіряємо кожне слово з першого речення
            for (StringBuffer word : firstSentenceWords) {
                if (!word.isEmpty() && isUniqueInFirstSentence(word, sentences)) {
                    return new StringBuffer(word.toString());
                }
            }

            return new StringBuffer(); // Унікальних слів не знайдено

        } catch (Exception e) {
            throw new RuntimeException("Помилка при обробці тексту: " + e.getMessage(), e);
        }
    }

    /**
     * Розділяє текст на речення
     * @param text текст у форматі StringBuffer
     * @return масив речень у форматі StringBuffer
     */
    private static StringBuffer[] splitIntoSentences(StringBuffer text) {
        StringBuffer tempBuffer = new StringBuffer(text.toString());
        java.util.List<StringBuffer> sentList = new java.util.ArrayList<>();

        StringBuffer currentSentence = new StringBuffer();

        for (int i = 0; i < tempBuffer.length(); i++) {
            char ch = tempBuffer.charAt(i);

            if (ch == '.' || ch == '!' || ch == '?') {
                if (currentSentence.length() > 0) {
                    sentList.add(new StringBuffer(currentSentence.toString().trim()));
                    currentSentence = new StringBuffer();
                }
            } else {
                currentSentence.append(ch);
            }
        }

        // Додаємо останнє речення, якщо воно є
        if (currentSentence.length() > 0) {
            sentList.add(new StringBuffer(currentSentence.toString().trim()));
        }

        return sentList.toArray(new StringBuffer[0]);
    }

    /**
     * Витягує слова з речення
     * @param sentence речення у форматі StringBuffer
     * @return масив слів у форматі StringBuffer
     */
    private static StringBuffer[] extractWords(StringBuffer sentence) {
        if (sentence == null || sentence.length() == 0) {
            return new StringBuffer[0];
        }

        java.util.List<StringBuffer> wordList = new java.util.ArrayList<>();
        StringBuffer currentWord = new StringBuffer();

        for (int i = 0; i < sentence.length(); i++) {
            char ch = sentence.charAt(i);

            if (Character.isLetter(ch)) {
                currentWord.append(Character.toLowerCase(ch));
            } else {
                if (currentWord.length() > 0) {
                    wordList.add(new StringBuffer(currentWord.toString()));
                    currentWord = new StringBuffer();
                }
            }
        }

        // Додаємо останнє слово, якщо воно є
        if (currentWord.length() > 0) {
            wordList.add(new StringBuffer(currentWord.toString()));
        }

        return wordList.toArray(new StringBuffer[0]);
    }

    /**
     * Перевіряє, чи є слово унікальним для першого речення
     * @param word слово для перевірки
     * @param sentences всі речення тексту
     * @return true, якщо слово є тільки в першому реченні
     */
    private static boolean isUniqueInFirstSentence(StringBuffer word, StringBuffer[] sentences) {

        for (int i = 1; i < sentences.length; i++) {
            StringBuffer[] wordsInSentence = extractWords(sentences[i]);

            for (StringBuffer wordInSentence : wordsInSentence) {
                if (areWordsEqual(word, wordInSentence)) {
                    return false; // Слово знайдено в іншому реченні
                }
            }
        }

        return true; // Слово унікальне для першого речення
    }

    /**
     * Порівнює два слова на рівність (без урахування регістру)
     * @param word1 перше слово
     * @param word2 друге слово
     * @return true, якщо слова рівні
     */
    private static boolean areWordsEqual(StringBuffer word1, StringBuffer word2) {
        if (word1.length() != word2.length()) {
            return false;
        }

        for (int i = 0; i < word1.length(); i++) {
            if (word1.charAt(i) != word2.charAt(i)) {
                return false;
            }
        }

        return true;
    }
}