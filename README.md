Практична робота №4 «Функціональне програмування в Java» з дисципліни "Програмування мовою Java". Варіант 5: Ващенко Владислав Олександрович.

- [Головна сторінка навчального проєкту](https://github.com/chdbc-samples/training-data-26)

Гілка об'єднує програми практичних робіт №2 і №3. Цикли, `Arrays.sort()`, `Collections.sort()`, `Collections.min()`, `Collections.max()` і бінарний пошук за значенням у Map замінено лямбда-виразами, посиланнями на методи й операціями Stream API. Результати операцій лишились ті самі.

## Завдання

Робота з файлами, масивами і колекціями:

```text
Тип: Duration
Файл даних: list/Duration.data
List: Vector
Set: TreeSet
Queue: PriorityQueue
Точне значення для пошуку: PT0H1M36S
Умова вибірки даних: пошук тривалостей, більших за 2 хвилини (PT2M)
Параметри вибірки даних: threshold = PT2M
```

Робота з Map:

```text
Назва record-класу рослини: Cactus (кактус)
Характеристики рослини: рід (String genus), довжина колючок, мм (Double spineLength)

Сортування:
- рід - за зростанням
- довжина колючок - за зростанням

Map<рослина, власник (власниця)>:
  Cactus{genus='Мамілярія', spineLength=5.5} -> Аліна
  Cactus{genus='Ехінокактус', spineLength=30.0} -> Роман
  Cactus{genus='Опунція', spineLength=2.1} -> Злата
  Cactus{genus='Мамілярія', spineLength=8.2} -> Владислав
  Cactus{genus='Астрофітум', spineLength=0.5} -> Аліна
  Cactus{genus='Цереус', spineLength=12.4} -> Матвій
  Cactus{genus='Опунція', spineLength=3.6} -> Вероніка
  Cactus{genus='Ребуція', spineLength=4.0} -> Ярослава
  Cactus{genus='Гімнокаліціум', spineLength=9.3} -> Давид
  Cactus{genus='Ехінопсис', spineLength=15.7} -> Лілія

Ключ/значення для додавання: Cactus{genus='Ферокактус', spineLength=40.2} -> Кирило
Ключ для пошуку і видалення: Cactus{genus='Опунція', spineLength=2.1}
Значення для пошуку і видалення: Аліна
Порівняти продуктивність: TreeMap з Hashtable
```

## Команди запуску

З кореня репозиторію у Windows PowerShell:

```powershell
chcp 65001
[Console]::OutputEncoding = [System.Text.Encoding]::UTF8

javac *.java
java BasicDataOperations "PT0H1M36S" "PT2M"
java BasicDataOperationsUsingMap
```

## Що змінилось у результатах

Позиції, мінімум і максимум, 125 значень вибірки, 40 повторів у TreeSet, peek() і poll() такі самі, як у роботі №2. Рядка «Переглянуто елементів» більше немає. Після сортування `dropWhile()` віддає значення за зростанням, а цикл роботи №2 ішов від кінця і друкував їх за спаданням.

У Map розміри, пошук за ключем, найменший і найбільший ключ, додавання й видалення такі самі, як у роботі №3. Пошук за значенням «Аліна» тепер бере першу пару в порядку обходу: у Hashtable це Мамілярія 5.5, у TreeMap Астрофітум 0.5.

Файли `list/Duration.sorted.*.data` після запуску не змінились.

## Логи виконання BasicDataOperations

<details>
<summary>Показати лог</summary>

```text
java BasicDataOperations "PT0H1M36S" "PT2M"
Точне значення для пошуку: PT1M36S
Завантажено значень: 200
LIST
List: до сортування
List: вибірка даних до сортування. Умова: тривалість більша за PT2M

========= Тривалість операції 'вибірка даних: Vector<Duration>, до сортування, умова: тривалість більша за PT2M': 1185700 нс =========
PT2M29S
PT3M
PT3M13S
PT2M18S
PT2M21S
PT2M44S
PT3M5S
PT2M7S
PT2M45S
PT2M11S
PT3M31S
PT2M40S
PT2M43S
PT3M9S
PT3M25S
PT3M33S
PT2M29S
PT2M37S
PT2M41S
PT3M8S
PT2M57S
PT2M16S
PT2M47S
PT2M17S
PT2M27S
PT2M34S
PT3M12S
PT3M39S
PT3M21S
PT3M32S
PT2M14S
PT3M1S
PT3M1S
PT2M36S
PT3M27S
PT3M9S
PT2M37S
PT2M17S
PT2M53S
PT2M59S
PT2M33S
PT3M29S
PT3M21S
PT2M5S
PT3M19S
PT3M16S
PT3M18S
PT2M20S
PT2M6S
PT2M48S
PT2M46S
PT2M8S
PT2M53S
PT2M23S
PT2M55S
PT3M24S
PT2M3S
PT3M20S
PT3M36S
PT2M12S
PT3M28S
PT3M13S
PT3M11S
PT3M40S
PT2M41S
PT2M1S
PT2M28S
PT3M26S
PT2M31S
PT3M22S
PT3M23S
PT3M14S
PT2M38S
PT2M4S
PT2M42S
PT3M3S
PT3M33S
PT2M9S
PT3M15S
PT2M2S
PT2M35S
PT2M49S
PT2M45S
PT2M24S
PT2M13S
PT2M52S
PT3M29S
PT3M37S
PT3M2S
PT3M7S
PT3M17S
PT2M10S
PT2M56S
PT3M37S
PT2M25S
PT2M1S
PT2M58S
PT2M30S
PT2M5S
PT2M22S
PT2M57S
PT2M26S
PT3M17S
PT2M15S
PT2M25S
PT2M21S
PT2M19S
PT2M32S
PT3M4S
PT3M38S
PT3M6S
PT2M50S
PT3M34S
PT3M25S
PT2M33S
PT3M10S
PT2M39S
PT2M9S
PT3M30S
PT3M5S
PT2M54S
PT2M51S
PT2M13S
PT2M49S
PT3M35S
У List знайдено 125 входжень (повтори враховано). Умова: тривалість більша за PT2M.

========= Тривалість операції 'пошук елемента 'PT1M36S' в Vector<Duration>, до сортування': 1695500 нс =========
Елемент 'PT1M36S' знайдено в Vector за позицією: 48

========= Тривалість операції 'визначення мiнiмального i максимального значення в Vector<Duration>, до сортування': 961900 нс =========
Найменше значення в List: PT1M1S
Найбільше значення в List: PT3M40S

========= Тривалість операції 'сортування Vector<Duration>': 2191700 нс =========
List: після сортування
List: вибірка даних після сортування. Умова: тривалість більша за PT2M

========= Тривалість операції 'вибірка даних: Vector<Duration>, після сортування, умова: тривалість більша за PT2M': 650601 нс =========
PT2M1S
PT2M1S
PT2M2S
PT2M3S
PT2M4S
PT2M5S
PT2M5S
PT2M6S
PT2M7S
PT2M8S
PT2M9S
PT2M9S
PT2M10S
PT2M11S
PT2M12S
PT2M13S
PT2M13S
PT2M14S
PT2M15S
PT2M16S
PT2M17S
PT2M17S
PT2M18S
PT2M19S
PT2M20S
PT2M21S
PT2M21S
PT2M22S
PT2M23S
PT2M24S
PT2M25S
PT2M25S
PT2M26S
PT2M27S
PT2M28S
PT2M29S
PT2M29S
PT2M30S
PT2M31S
PT2M32S
PT2M33S
PT2M33S
PT2M34S
PT2M35S
PT2M36S
PT2M37S
PT2M37S
PT2M38S
PT2M39S
PT2M40S
PT2M41S
PT2M41S
PT2M42S
PT2M43S
PT2M44S
PT2M45S
PT2M45S
PT2M46S
PT2M47S
PT2M48S
PT2M49S
PT2M49S
PT2M50S
PT2M51S
PT2M52S
PT2M53S
PT2M53S
PT2M54S
PT2M55S
PT2M56S
PT2M57S
PT2M57S
PT2M58S
PT2M59S
PT3M
PT3M1S
PT3M1S
PT3M2S
PT3M3S
PT3M4S
PT3M5S
PT3M5S
PT3M6S
PT3M7S
PT3M8S
PT3M9S
PT3M9S
PT3M10S
PT3M11S
PT3M12S
PT3M13S
PT3M13S
PT3M14S
PT3M15S
PT3M16S
PT3M17S
PT3M17S
PT3M18S
PT3M19S
PT3M20S
PT3M21S
PT3M21S
PT3M22S
PT3M23S
PT3M24S
PT3M25S
PT3M25S
PT3M26S
PT3M27S
PT3M28S
PT3M29S
PT3M29S
PT3M30S
PT3M31S
PT3M32S
PT3M33S
PT3M33S
PT3M34S
PT3M35S
PT3M36S
PT3M37S
PT3M37S
PT3M38S
PT3M39S
PT3M40S
У List знайдено 125 входжень (повтори враховано). Умова: тривалість більша за PT2M.

========= Тривалість операції 'пошук елемента 'PT1M36S' в Vector<Duration>, після сортування': 28500 нс =========
Елемент 'PT1M36S' знайдено в Vector за позицією: 44

========= Тривалість операції 'визначення мiнiмального i максимального значення в Vector<Duration>, після сортування': 2100 нс =========
Найменше значення в List: PT1M1S
Найбільше значення в List: PT3M40S
Масив: до сортування
Масив: вибірка даних до сортування. Умова: тривалість більша за PT2M

========= Тривалість операції 'вибірка даних: масив Duration[], до сортування, умова: тривалість більша за PT2M': 696201 нс =========
PT2M29S
PT3M
PT3M13S
PT2M18S
PT2M21S
PT2M44S
PT3M5S
PT2M7S
PT2M45S
PT2M11S
PT3M31S
PT2M40S
PT2M43S
PT3M9S
PT3M25S
PT3M33S
PT2M29S
PT2M37S
PT2M41S
PT3M8S
PT2M57S
PT2M16S
PT2M47S
PT2M17S
PT2M27S
PT2M34S
PT3M12S
PT3M39S
PT3M21S
PT3M32S
PT2M14S
PT3M1S
PT3M1S
PT2M36S
PT3M27S
PT3M9S
PT2M37S
PT2M17S
PT2M53S
PT2M59S
PT2M33S
PT3M29S
PT3M21S
PT2M5S
PT3M19S
PT3M16S
PT3M18S
PT2M20S
PT2M6S
PT2M48S
PT2M46S
PT2M8S
PT2M53S
PT2M23S
PT2M55S
PT3M24S
PT2M3S
PT3M20S
PT3M36S
PT2M12S
PT3M28S
PT3M13S
PT3M11S
PT3M40S
PT2M41S
PT2M1S
PT2M28S
PT3M26S
PT2M31S
PT3M22S
PT3M23S
PT3M14S
PT2M38S
PT2M4S
PT2M42S
PT3M3S
PT3M33S
PT2M9S
PT3M15S
PT2M2S
PT2M35S
PT2M49S
PT2M45S
PT2M24S
PT2M13S
PT2M52S
PT3M29S
PT3M37S
PT3M2S
PT3M7S
PT3M17S
PT2M10S
PT2M56S
PT3M37S
PT2M25S
PT2M1S
PT2M58S
PT2M30S
PT2M5S
PT2M22S
PT2M57S
PT2M26S
PT3M17S
PT2M15S
PT2M25S
PT2M21S
PT2M19S
PT2M32S
PT3M4S
PT3M38S
PT3M6S
PT2M50S
PT3M34S
PT3M25S
PT2M33S
PT3M10S
PT2M39S
PT2M9S
PT3M30S
PT3M5S
PT2M54S
PT2M51S
PT2M13S
PT2M49S
PT3M35S
У масиві знайдено 125 входжень (повтори враховано). Умова: тривалість більша за PT2M.

========= Тривалість операції 'пошук елемента 'PT1M36S' в масивi Duration[], до сортування': 1128200 нс =========
Елемент 'PT1M36S' знайдено в масивi за позицією: 48

========= Тривалість операції 'визначення мiнiмального i максимального значення в масивi Duration[], до сортування': 327400 нс =========
Найменше значення в масивi: PT1M1S
Найбільше значення в масивi: PT3M40S

========= Тривалість операції 'сортування масиву Duration[]': 460100 нс =========
Масив: після сортування
Масив: вибірка даних після сортування. Умова: тривалість більша за PT2M

========= Тривалість операції 'вибірка даних: масив Duration[], після сортування, умова: тривалість більша за PT2M': 354700 нс =========
PT2M1S
PT2M1S
PT2M2S
PT2M3S
PT2M4S
PT2M5S
PT2M5S
PT2M6S
PT2M7S
PT2M8S
PT2M9S
PT2M9S
PT2M10S
PT2M11S
PT2M12S
PT2M13S
PT2M13S
PT2M14S
PT2M15S
PT2M16S
PT2M17S
PT2M17S
PT2M18S
PT2M19S
PT2M20S
PT2M21S
PT2M21S
PT2M22S
PT2M23S
PT2M24S
PT2M25S
PT2M25S
PT2M26S
PT2M27S
PT2M28S
PT2M29S
PT2M29S
PT2M30S
PT2M31S
PT2M32S
PT2M33S
PT2M33S
PT2M34S
PT2M35S
PT2M36S
PT2M37S
PT2M37S
PT2M38S
PT2M39S
PT2M40S
PT2M41S
PT2M41S
PT2M42S
PT2M43S
PT2M44S
PT2M45S
PT2M45S
PT2M46S
PT2M47S
PT2M48S
PT2M49S
PT2M49S
PT2M50S
PT2M51S
PT2M52S
PT2M53S
PT2M53S
PT2M54S
PT2M55S
PT2M56S
PT2M57S
PT2M57S
PT2M58S
PT2M59S
PT3M
PT3M1S
PT3M1S
PT3M2S
PT3M3S
PT3M4S
PT3M5S
PT3M5S
PT3M6S
PT3M7S
PT3M8S
PT3M9S
PT3M9S
PT3M10S
PT3M11S
PT3M12S
PT3M13S
PT3M13S
PT3M14S
PT3M15S
PT3M16S
PT3M17S
PT3M17S
PT3M18S
PT3M19S
PT3M20S
PT3M21S
PT3M21S
PT3M22S
PT3M23S
PT3M24S
PT3M25S
PT3M25S
PT3M26S
PT3M27S
PT3M28S
PT3M29S
PT3M29S
PT3M30S
PT3M31S
PT3M32S
PT3M33S
PT3M33S
PT3M34S
PT3M35S
PT3M36S
PT3M37S
PT3M37S
PT3M38S
PT3M39S
PT3M40S
У масиві знайдено 125 входжень (повтори враховано). Умова: тривалість більша за PT2M.

========= Тривалість операції 'пошук елемента 'PT1M36S' в масивi Duration[], після сортування': 9700 нс =========
Елемент 'PT1M36S' знайдено в масивi за позицією: 44

========= Тривалість операції 'визначення мiнiмального i максимального значення в масивi Duration[], після сортування': 200 нс =========
Найменше значення в масивi: PT1M1S
Найбільше значення в масивi: PT3M40S
SET

========= Тривалість операції 'пошук елемента 'PT1M36S' в TreeSet<Duration>': 1378899 нс =========
Елемент 'PT1M36S' знайдено в TreeSet

========= Тривалість операції 'визначення мiнiмального i максимального значення в TreeSet<Duration>': 333499 нс =========
Найменше значення в TreeSet: PT1M1S
Найбільше значення в TreeSet: PT3M40S
Кiлькiсть вхiдних значень: 200
Кiлькiсть елементiв в TreeSet: 160
Повторних входжень, вiдкинутих TreeSet: 40
QUEUE

========= Тривалість операції 'пошук елемента 'PT1M36S' в PriorityQueue<Duration>': 347201 нс =========
Елемент 'PT1M36S' знайдено в Queue

========= Тривалість операції 'визначення мiнiмального i максимального значення в PriorityQueue<Duration>': 386900 нс =========
Найменше значення в Queue: PT1M1S
Найбільше значення в Queue: PT3M40S
Головний елемент черги (peek): PT1M1S
Видалений елемент черги (poll): PT1M1S
Новий головний елемент черги: PT1M1S
```

</details>

## Логи виконання BasicDataOperationsUsingMap

```text
java BasicDataOperationsUsingMap
========= Операції з Hashtable =========
Початковий розмір Hashtable: 10

========= Тривалість операції 'пошук за ключем в Hashtable': 386300 нс =========
Елемент з ключем 'Cactus{genus='Опунція', spineLength=2.1, hashCode=1592474845}' знайдено. Власник: Злата

========= Тривалість операції 'пошук за значенням в Hashtable': 2348600 нс =========
Власника 'Аліна' знайдено. Кактус: Cactus{genus='Мамілярія', spineLength=5.5, hashCode=-1359369911}

========= Тривалість операції 'визначення найменшого й найбільшого ключа в Hashtable': 1082601 нс =========
Найменший ключ: Cactus{genus='Астрофітум', spineLength=0.5, hashCode=83167110}, найбільший ключ: Cactus{genus='Цереус', spineLength=12.4, hashCode=1806639071}

=== Пари ключ-значення в Hashtable ===
  Cactus{genus='Мамілярія', spineLength=5.5, hashCode=-1359369911} -> Аліна
  Cactus{genus='Ехінопсис', spineLength=15.7, hashCode=2003273134} -> Лілія
  Cactus{genus='Опунція', spineLength=3.6, hashCode=1591688413} -> Вероніка
  Cactus{genus='Ребуція', spineLength=4.0, hashCode=-1299146776} -> Ярослава
  Cactus{genus='Цереус', spineLength=12.4, hashCode=1806639071} -> Матвій
  Cactus{genus='Астрофітум', spineLength=0.5, hashCode=83167110} -> Аліна
  Cactus{genus='Мамілярія', spineLength=8.2, hashCode=-1792431799} -> Владислав
  Cactus{genus='Ехінокактус', spineLength=30.0, hashCode=-1635946979} -> Роман
  Cactus{genus='Гімнокаліціум', spineLength=9.3, hashCode=1209001807} -> Давид
  Cactus{genus='Опунція', spineLength=2.1, hashCode=1592474845} -> Злата

========= Тривалість операції 'виведення пар ключ-значення в Hashtable': 565201 нс =========

========= Тривалість операції 'сортування Hashtable за ключами': 2739700 нс =========

=== Пари ключ-значення в Hashtable ===
  Cactus{genus='Гімнокаліціум', spineLength=9.3, hashCode=1209001807} -> Давид
  Cactus{genus='Ехінопсис', spineLength=15.7, hashCode=2003273134} -> Лілія
  Cactus{genus='Мамілярія', spineLength=8.2, hashCode=-1792431799} -> Владислав
  Cactus{genus='Цереус', spineLength=12.4, hashCode=1806639071} -> Матвій
  Cactus{genus='Ребуція', spineLength=4.0, hashCode=-1299146776} -> Ярослава
  Cactus{genus='Опунція', spineLength=2.1, hashCode=1592474845} -> Злата
  Cactus{genus='Ехінокактус', spineLength=30.0, hashCode=-1635946979} -> Роман
  Cactus{genus='Мамілярія', spineLength=5.5, hashCode=-1359369911} -> Аліна
  Cactus{genus='Астрофітум', spineLength=0.5, hashCode=83167110} -> Аліна
  Cactus{genus='Опунція', spineLength=3.6, hashCode=1591688413} -> Вероніка

========= Тривалість операції 'виведення пар ключ-значення в Hashtable': 334300 нс =========

========= Тривалість операції 'пошук за ключем в Hashtable': 30100 нс =========
Елемент з ключем 'Cactus{genus='Опунція', spineLength=2.1, hashCode=1592474845}' знайдено. Власник: Злата

========= Тривалість операції 'пошук за значенням в Hashtable': 16900 нс =========
Власника 'Аліна' знайдено. Кактус: Cactus{genus='Мамілярія', spineLength=5.5, hashCode=-1359369911}

========= Тривалість операції 'визначення найменшого й найбільшого ключа в Hashtable': 22500 нс =========
Найменший ключ: Cactus{genus='Астрофітум', spineLength=0.5, hashCode=83167110}, найбільший ключ: Cactus{genus='Цереус', spineLength=12.4, hashCode=1806639071}

========= Тривалість операції 'додавання запису до Hashtable': 31200 нс =========
Додано новий запис: кактус='Cactus{genus='Ферокактус', spineLength=40.2, hashCode=-573600136}', власник='Кирило'

========= Тривалість операції 'видалення за ключем з Hashtable': 26101 нс =========
Видалено запис з ключем 'Cactus{genus='Опунція', spineLength=2.1, hashCode=1592474845}'. Власник був: Злата

========= Тривалість операції 'видалення за значенням з Hashtable': 2078400 нс =========
Видалено 2 записів з власником 'Аліна'
Кінцевий розмір Hashtable: 8


========= Операції з TreeMap =========
Початковий розмір TreeMap: 10

========= Тривалість операції 'пошук за ключем в TreeMap': 6799 нс =========
Елемент з ключем 'Cactus{genus='Опунція', spineLength=2.1, hashCode=1592474845}' знайдено. Власник: Злата

========= Тривалість операції 'пошук за значенням в TreeMap': 737900 нс =========
Власника 'Аліна' знайдено. Кактус: Cactus{genus='Астрофітум', spineLength=0.5, hashCode=83167110}

========= Тривалість операції 'визначення найменшого й найбільшого ключа в TreeMap': 18600 нс =========
Найменший ключ: Cactus{genus='Астрофітум', spineLength=0.5, hashCode=83167110}, найбільший ключ: Cactus{genus='Цереус', spineLength=12.4, hashCode=1806639071}

=== Пари ключ-значення в TreeMap ===
  Cactus{genus='Астрофітум', spineLength=0.5, hashCode=83167110} -> Аліна
  Cactus{genus='Гімнокаліціум', spineLength=9.3, hashCode=1209001807} -> Давид
  Cactus{genus='Ехінокактус', spineLength=30.0, hashCode=-1635946979} -> Роман
  Cactus{genus='Ехінопсис', spineLength=15.7, hashCode=2003273134} -> Лілія
  Cactus{genus='Мамілярія', spineLength=5.5, hashCode=-1359369911} -> Аліна
  Cactus{genus='Мамілярія', spineLength=8.2, hashCode=-1792431799} -> Владислав
  Cactus{genus='Опунція', spineLength=2.1, hashCode=1592474845} -> Злата
  Cactus{genus='Опунція', spineLength=3.6, hashCode=1591688413} -> Вероніка
  Cactus{genus='Ребуція', spineLength=4.0, hashCode=-1299146776} -> Ярослава
  Cactus{genus='Цереус', spineLength=12.4, hashCode=1806639071} -> Матвій

========= Тривалість операції 'виведення пар ключ-значення в TreeMap': 594001 нс =========

========= Тривалість операції 'додавання запису до TreeMap': 6301 нс =========
Додано новий запис: кактус='Cactus{genus='Ферокактус', spineLength=40.2, hashCode=-573600136}', власник='Кирило'

========= Тривалість операції 'видалення за ключем з TreeMap': 7800 нс =========
Видалено запис з ключем 'Cactus{genus='Опунція', spineLength=2.1, hashCode=1592474845}'. Власник був: Злата

========= Тривалість операції 'видалення за значенням з TreeMap': 515601 нс =========
Видалено 2 записів з власником 'Аліна'
Кінцевий розмір TreeMap: 8
```
