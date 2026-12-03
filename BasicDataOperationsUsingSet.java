import java.time.Duration;
import java.util.Arrays;
import java.util.TreeSet;
import java.util.Set;

/**
 * Клас BasicDataOperationsUsingSet реалізує операції з множиною TreeSet для Duration.
 *
 * <p>Методи класу:</p>
 * <ul>
 *   <li>{@link #executeDataAnalysis()} - Запускає аналіз даних.</li>
 *   <li>{@link #findInSet()} - Пошук значення в множині Duration.</li>
 *   <li>{@link #locateMinMaxInSet()} - Знаходить мінімальне і максимальне значення в множині.</li>
 *   <li>{@link #analyzeDuplicates()} - Порівнює кількість вхідних значень і елементів множини.</li>
 * </ul>
 */
public class BasicDataOperationsUsingSet {
    Duration valueToSearch;
    int sourceValueCount;
    Set<Duration> valueSet = new TreeSet<>();

    /**
     * Конструктор, який iнiцiалiзує об'єкт з готовими даними.
     *
     * @param valueToSearch Значення для пошуку
     * @param valueArray Масив Duration
     */
    BasicDataOperationsUsingSet(Duration valueToSearch, Duration[] valueArray) {
        this.valueToSearch = valueToSearch;
        this.sourceValueCount = valueArray.length;
        this.valueSet = new TreeSet<>(Arrays.asList(valueArray));
    }

    /**
     * Запускає комплексний аналіз даних з використанням множини TreeSet.
     *
     * Метод виконує пошук, визначення граничних значень і аналіз повторів у множині Duration.
     */
    public void executeDataAnalysis() {
        findInSet();
        locateMinMaxInSet();
        analyzeDuplicates();

        // зберігаємо до файлу унікальні значення з TreeSet (без повторів); TreeSet уже впорядкований,
        // sorted() лишаємо, щоб код не залежав від реалізації Set
        Duration[] sortedSetValues = valueSet.stream()
                .sorted()
                .toArray(Duration[]::new);
        DataFileHandler.writeArrayToFile(sortedSetValues, BasicDataOperations.SORTED_FILE_PREFIX + ".set.data");
    }

    /**
     * Здійснює пошук конкретного значення в множині тривалостей.
     */
    private void findInSet() {
        // назву операції будуємо до заміру, щоб склеювання рядка не потрапило у вимір
        String operationName = "пошук елемента '" + valueToSearch + "' в TreeSet<Duration>";
        long timeStart = System.nanoTime();

        // anyMatch() перебирає елементи потоку, доки предикат не поверне true. Це лінійний пошук, O(n).
        // contains() у TreeSet спускався б червоно-чорним деревом від кореня і знаходив елемент
        // за O(log n), але потік про будову дерева не знає і йде по елементах по черзі.
        boolean elementExists = this.valueSet.stream()
                .anyMatch(value -> value.equals(valueToSearch));

        PerformanceTracker.displayOperationTime(timeStart, operationName);

        if (elementExists) {
            System.out.println("Елемент '" + valueToSearch + "' знайдено в TreeSet");
        } else {
            System.out.println("Елемент '" + valueToSearch + "' відсутній в TreeSet.");
        }
    }

    /**
     * Визначає найменше та найбільше значення в множині Duration.
     */
    private void locateMinMaxInSet() {
        if (valueSet == null || valueSet.isEmpty()) {
            System.out.println("TreeSet є пустим або не ініціалізованим.");
            return;
        }

        long timeStart = System.nanoTime();

        // TreeSet зберігає елементи впорядкованими, тому найменше значення лежить у крайньому
        // лівому вузлі, а найбільше у крайньому правому: first() і last() дістали б їх за O(log n).
        // min() і max() потоку цього не знають і переглядають усю множину,
        // порівнюючи елементи через compareTo(); кожен виклик O(n).
        // Обидва повертають Optional<Duration>; множина не порожня, тому значення є.
        Duration minValue = valueSet.stream()
                .min(Duration::compareTo)
                .orElseThrow();
        Duration maxValue = valueSet.stream()
                .max(Duration::compareTo)
                .orElseThrow();

        PerformanceTracker.displayOperationTime(timeStart, "визначення мiнiмального i максимального значення в TreeSet<Duration>");

        System.out.println("Найменше значення в TreeSet: " + minValue);
        System.out.println("Найбільше значення в TreeSet: " + maxValue);
    }

    /**
     * Порівнює кількість вхідних значень і елементів множини: різниця — це відкинуті повтори.
     */
    private void analyzeDuplicates() {
        System.out.println("Кiлькiсть вхiдних значень: " + sourceValueCount);
        System.out.println("Кiлькiсть елементiв в TreeSet: " + valueSet.size());
        System.out.println("Повторних входжень, вiдкинутих TreeSet: " + (sourceValueCount - valueSet.size()));
    }
}
