import java.util.*;

public class WordFrequencyCounter {
    public static void main(String[] args) {
        // Заданная строка с текстом на английском языке
        String text = "The quick brown fox jumps over the lazy dog. " +
                     "The quick brown fox runs fast and the lazy dog sleeps. " +
                     "A quick brown fox and a lazy dog are good friends.";

        System.out.println("Исходный текст:");
        System.out.println(text);
        System.out.println();

        // Получаем и выводим все уникальные слова с их частотой
        Map<String, Integer> wordFrequency = countWordFrequency(text);

        System.out.println("Уникальные слова и их частота:");
        printWordFrequency(wordFrequency);
    }

    /**
     * Метод для подсчета частоты слов в тексте
     * @param text исходный текст
     * @return Map, где ключ - слово, значение - частота встречаемости
     */
    public static Map<String, Integer> countWordFrequency(String text) {
        // Создаем HashMap для хранения слов и их частоты
        Map<String, Integer> frequencyMap = new HashMap<>();

        if (text == null || text.isEmpty()) {
            return frequencyMap;
        }

        // Разбиваем текст на слова, используя регулярное выражение
        // Учитываем пробелы, знаки препинания и другие не-буквенные символы как разделители
        String[] words = text.split("[\\s\\p{Punct}]+");

        for (String word : words) {
            if (!word.isEmpty()) {
                // Приводим слово к нижнему регистру (игнорируем регистр букв)
                String normalizedWord = word.toLowerCase();

                // Обновляем частоту слова в карте
                frequencyMap.put(normalizedWord, frequencyMap.getOrDefault(normalizedWord, 0) + 1);
            }
        }

        return frequencyMap;
    }

    /**
     * Метод для красивого вывода частоты слов
     * @param frequencyMap карта с частотой слов
     */
    public static void printWordFrequency(Map<String, Integer> frequencyMap) {
        if (frequencyMap.isEmpty()) {
            System.out.println("Текст не содержит слов.");
            return;
        }

        // Сортируем слова по алфавиту для удобного отображения
        List<String> sortedWords = new ArrayList<>(frequencyMap.keySet());
        Collections.sort(sortedWords);

        // Выводим слова и их частоту
        for (String word : sortedWords) {
            int frequency = frequencyMap.get(word);
            System.out.printf("'%s' -> %d раз(а)%n", word, frequency);
        }

        // Дополнительная статистика
        System.out.println();
        System.out.println("Статистика:");
        System.out.println("Всего уникальных слов: " + frequencyMap.size());
        System.out.println("Общее количество слов в тексте: " +
                          frequencyMap.values().stream().mapToInt(Integer::intValue).sum());
    }

    /**
     * Дополнительный метод для вывода слов, отсортированных по частоте (по убыванию)
     */
    public static void printWordsByFrequency(Map<String, Integer> frequencyMap) {
        System.out.println("\nСлова, отсортированные по частоте (по убыванию):");

        // Создаем список записей карты
        List<Map.Entry<String, Integer>> entries = new ArrayList<>(frequencyMap.entrySet());

        // Сортируем по частоте (по убыванию)
        entries.sort((e1, e2) -> e2.getValue().compareTo(e1.getValue()));

        // Выводим отсортированный список
        for (Map.Entry<String, Integer> entry : entries) {
            System.out.printf("'%s' -> %d раз(а)%n", entry.getKey(), entry.getValue());
        }
    }
}
