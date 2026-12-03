import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.format.DateTimeParseException;
import java.util.Arrays;
import java.util.stream.Collectors;

/**
 * Клас DataFileHandler управляє роботою з файлами даних Duration.
 */
public class DataFileHandler {
    /**
     * Завантажує масив об'єктів Duration з файлу.
     *
     * @param filePath Шлях до файлу з даними.
     * @return Масив об'єктів Duration.
     */
    public static Duration[] loadArrayFromFile(String filePath) {
        // кодування UTF-8 задаємо явно, щоб читання не залежало від налаштувань системи
        try (BufferedReader fileReader = new BufferedReader(new FileReader(filePath, StandardCharsets.UTF_8))) {
            return fileReader.lines()
                    // видаляємо BOM на початку файлу та пробіли по краях рядка
                    .map(currentLine -> currentLine.replaceAll("^\\uFEFF", "").trim())
                    // пропускаємо порожні рядки
                    .filter(currentLine -> !currentLine.isEmpty())
                    // Duration.parse читає формат ISO-8601, наприклад PT0H1M55S; окремий форматер не потрібен
                    .map(Duration::parse)
                    // збираємо елементи потоку в масив
                    .toArray(Duration[]::new);
        } catch (IOException ioException) {
            throw new java.io.UncheckedIOException("Не вдалося прочитати " + filePath + ": " + ioException.getMessage(), ioException);
        } catch (DateTimeParseException parseException) {
            // лямбда-вираз у map() не може кинути IOException, тому помилка формату рядка
            // приходить як DateTimeParseException без номера рядка
            throw new java.io.UncheckedIOException("Некоректні дані у файлі " + filePath + ": " + parseException.getMessage(),
                    new IOException(parseException));
        }
    }

    /**
     * Зберігає масив об'єктів Duration у файл.
     *
     * @param valueArray Масив об'єктів Duration.
     * @param filePath Шлях до файлу для збереження.
     */
    public static void writeArrayToFile(Duration[] valueArray, String filePath) {
        // FileWriter перезаписує файл при кожному запуску; кодування також UTF-8
        try (BufferedWriter fileWriter = new BufferedWriter(new FileWriter(filePath, StandardCharsets.UTF_8))) {
            // перетворюємо кожне значення на рядок і з'єднуємо рядки розділювачем
            String content = Arrays.stream(valueArray)
                    .map(Duration::toString)
                    .collect(Collectors.joining(System.lineSeparator()));

            fileWriter.write(content);
            // для порожнього масиву файл лишається порожнім
            if (valueArray.length > 0) {
                fileWriter.newLine();
            }
        } catch (IOException ioException) {
            throw new java.io.UncheckedIOException("Не вдалося записати " + filePath + ": " + ioException.getMessage(), ioException);
        }
    }
}
