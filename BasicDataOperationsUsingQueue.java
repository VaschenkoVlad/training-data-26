import java.time.Duration;
import java.util.Queue;
import java.util.Arrays;
import java.util.PriorityQueue;

/**
 * Клас BasicDataOperationsUsingQueue реалізує роботу з колекціями типу Queue для Duration.
 *
 * <p>Основні функції класу:</p>
 * <ul>
 *   <li>{@link #runDataProcessing()} - Запускає комплекс операцій з даними.</li>
 *   <li>{@link #findInQueue()} - Пошук значення в черзі Duration.</li>
 *   <li>{@link #locateMinMaxInQueue()} - Знаходить граничні значення в черзі.</li>
 *   <li>{@link #performQueueOperations()} - Виконує операції peek і poll з чергою.</li>
 * </ul>
 *
 */
public class BasicDataOperationsUsingQueue {
    private Duration valueToSearch;
    private Queue<Duration> valueQueue;

    /**
     * Конструктор, який iнiцiалiзує об'єкт з готовими даними.
     *
     * @param valueToSearch Значення для пошуку
     * @param valueArray Масив Duration
     */
    BasicDataOperationsUsingQueue(Duration valueToSearch, Duration[] valueArray) {
        this.valueToSearch = valueToSearch;
        this.valueQueue = new PriorityQueue<>(Arrays.asList(valueArray));
    }

    /**
     * Запускає комплексну обробку даних з використанням черги.
     *
     * Метод виконує пошук і визначення граничних значень у черзі Duration,
     * а потім операції peek і poll.
     */
    public void runDataProcessing() {
        findInQueue();
        locateMinMaxInQueue();

        // зберігаємо до файлу відсортовані значення з PriorityQueue (з повторами);
        // порядок обходу черги не є відсортованим, тому сортуємо потік її елементів;
        // потік лише читає чергу і не змінює її
        Duration[] sortedQueueValues = valueQueue.stream()
                .sorted()
                .toArray(Duration[]::new);
        DataFileHandler.writeArrayToFile(sortedQueueValues, BasicDataOperations.SORTED_FILE_PREFIX + ".queue.data");

        // Вилучення виконуємо після пошуку і запису файлу, щоб вони працювали з повним складом черги.
        performQueueOperations();
    }

    /**
     * Здійснює пошук конкретного значення в черзі тривалостей.
     */
    private void findInQueue() {
        // назву операції будуємо до заміру, щоб склеювання рядка не потрапило у вимір
        String operationName = "пошук елемента '" + valueToSearch + "' в PriorityQueue<Duration>";
        // вимірюємо час пошуку в черзі
        long timeStart = System.nanoTime();

        // PriorityQueue зберігає елементи як бінарну купу в масиві: кожен батьківський елемент
        // не більший за своїх нащадків, але між «сусідніми» гілками порядку немає.
        // Тому бінарний пошук неможливий. anyMatch() перебирає елементи потоку черги
        // й порівнює кожен через equals(), доки не знайде збіг. Це лінійний пошук, O(n).
        boolean elementExists = this.valueQueue.stream()
                .anyMatch(value -> value.equals(valueToSearch));

        PerformanceTracker.displayOperationTime(timeStart, operationName);

        if (elementExists) {
            System.out.println("Елемент '" + valueToSearch + "' знайдено в Queue");
        } else {
            System.out.println("Елемент '" + valueToSearch + "' відсутній в Queue.");
        }
    }

    /**
     * Визначає найменше та найбільше значення в черзі Duration.
     */
    private void locateMinMaxInQueue() {
        if (valueQueue == null || valueQueue.isEmpty()) {
            System.out.println("Черга є пустою або не ініціалізованою.");
            return;
        }

        // відстежуємо час пошуку граничних значень
        long timeStart = System.nanoTime();

        // min() і max() потоку переглядають усі елементи черги
        // і порівнюють їх через compareTo(), тому кожен виклик займає O(n).
        // Найменший елемент купи завжди лежить у її корені, тож його можна було б отримати
        // через peek() за O(1). Найбільший може бути в будь-якому листку купи, тому
        // для максимуму без повного перегляду не обійтися.
        // Обидва повертають Optional<Duration>; черга не порожня, тому значення є.
        Duration minValue = valueQueue.stream()
                .min(Duration::compareTo)
                .orElseThrow();
        Duration maxValue = valueQueue.stream()
                .max(Duration::compareTo)
                .orElseThrow();

        PerformanceTracker.displayOperationTime(timeStart, "визначення мiнiмального i максимального значення в PriorityQueue<Duration>");

        System.out.println("Найменше значення в Queue: " + minValue);
        System.out.println("Найбільше значення в Queue: " + maxValue);
    }

    /**
     * Виконує операції peek і poll з чергою Duration.
     */
    private void performQueueOperations() {
        if (valueQueue == null || valueQueue.isEmpty()) {
            System.out.println("Черга є пустою або не ініціалізованою.");
            return;
        }

        // peek() повертає корінь купи, тобто найменше значення, не видаляючи її; O(1).
        Duration headElement = valueQueue.peek();
        System.out.println("Головний елемент черги (peek): " + headElement);

        // poll() видаляє корінь: на його місце стає останній елемент купи і «просідає» вниз,
        // доки не відновиться порядок купи; O(log n). Новим коренем стає наступне найменше значення.
        headElement = valueQueue.poll();
        System.out.println("Видалений елемент черги (poll): " + headElement);

        headElement = valueQueue.peek();
        System.out.println("Новий головний елемент черги: " + headElement);
    }
}
