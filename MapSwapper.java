import java.util.*;

public class MapSwapper {
    public static <K, V> Map<V, K> swapKeysAndValues(Map<K, V> originalMap) {
        if (originalMap == null) {
            return new HashMap<>();
        }

        Map<V, K> swappedMap = new HashMap<>();

        for (Map.Entry<K, V> entry : originalMap.entrySet()) {
            K key = entry.getKey();
            V value = entry.getValue();

            // Проверяем, нет ли дублирующихся значений
            if (swappedMap.containsKey(value)) {
                throw new IllegalArgumentException(
                    "Нельзя поменять ключи и значения местами: " +
                    "значение '" + value + "' встречается несколько раз. " +
                    "Ключи должны быть уникальными в новой Map."
                );
            }

            swappedMap.put(value, key);
        }

        return swappedMap;
    }

    public static <K, V> Map<V, List<K>> swapKeysAndValuesWithDuplicates(Map<K, V> originalMap) {
        if (originalMap == null) {
            return new HashMap<>();
        }

        Map<V, List<K>> swappedMap = new HashMap<>();

        for (Map.Entry<K, V> entry : originalMap.entrySet()) {
            K key = entry.getKey();
            V value = entry.getValue();

            // Если значения еще нет в новой Map, создаем новый список
            swappedMap.computeIfAbsent(value, k -> new ArrayList<>()).add(key);
        }

        return swappedMap;
    }

    public static void main(String[] args) {
        System.out.println("=== Демонстрация метода swapKeysAndValues ===");

        // Тест 1: Обычный случай без дублирующихся значений
        System.out.println("\n1. Map без дублирующихся значений:");
        Map<String, Integer> map1 = new HashMap<>();
        map1.put("один", 1);
        map1.put("два", 2);
        map1.put("три", 3);

        System.out.println("Исходная Map: " + map1);

        Map<Integer, String> swapped1 = swapKeysAndValues(map1);
        System.out.println("После обмена: " + swapped1);

        // Тест 2: С дублирующимися значениями (вызовет исключение)
        System.out.println("\n2. Map с дублирующимися значениями:");
        Map<String, Integer> map2 = new HashMap<>();
        map2.put("первый", 1);
        map2.put("второй", 2);
        map2.put("тоже первый", 1); // Дублирующееся значение!

        System.out.println("Исходная Map: " + map2);

        try {
            Map<Integer, String> swapped2 = swapKeysAndValues(map2);
            System.out.println("После обмена: " + swapped2);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        // Тест 3: Использование версии с поддержкой дублирующихся значений
        System.out.println("\n3. Обработка дублирующихся значений:");
        Map<Integer, String> map3 = new HashMap<>();
        map3.put(1, "яблоко");
        map3.put(2, "банан");
        map3.put(3, "яблоко"); // Дублирующееся значение
        map3.put(4, "апельсин");
        map3.put(5, "банан"); // Еще одно дублирующееся значение

        System.out.println("Исходная Map: " + map3);

        Map<String, List<Integer>> swapped3 = swapKeysAndValuesWithDuplicates(map3);
        System.out.println("После обмена (с дубликатами): " + swapped3);

        // Тест 4: С различными типами
        System.out.println("\n4. Map с различными типами:");
        Map<Double, Boolean> map4 = new HashMap<>();
        map4.put(1.5, true);
        map4.put(2.7, false);
        map4.put(3.1, true);

        System.out.println("Исходная Map: " + map4);

        Map<Boolean, List<Double>> swapped4 = swapKeysAndValuesWithDuplicates(map4);
        System.out.println("После обмена: " + swapped4);

        // Тест 5: Пустая Map
        System.out.println("\n5. Пустая Map:");
        Map<String, String> emptyMap = new HashMap<>();
        System.out.println("Исходная Map: " + emptyMap);

        Map<String, String> swappedEmpty = swapKeysAndValues(emptyMap);
        System.out.println("После обмена: " + swappedEmpty);

        // Тест 6: Map с null значениями
        System.out.println("\n6. Map с null значениями:");
        Map<String, String> mapWithNulls = new HashMap<>();
        mapWithNulls.put("ключ1", "значение1");
        mapWithNulls.put("ключ2", null);
        mapWithNulls.put("ключ3", "значение3");

        System.out.println("Исходная Map: " + mapWithNulls);

        try {
            Map<String, String> swappedWithNulls = swapKeysAndValues(mapWithNulls);
            System.out.println("После обмена: " + swappedWithNulls);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
