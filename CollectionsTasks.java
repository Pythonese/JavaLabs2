import java.util.*;

public class CollectionsTasks {
    public static void main(String[] args) {
        // a) Создайте массив из N случайных чисел от 0 до 100
        int N = 15; // можно изменить размер
        int[] array = new int[N];
        Random random = new Random();

        System.out.println("a) Исходный массив:");
        for (int i = 0; i < N; i++) {
            array[i] = random.nextInt(101); // 0-100
            System.out.print(array[i] + " ");
        }
        System.out.println();

        // b) На основе массива создайте список List
        List<Integer> list = new ArrayList<>();
        for (int num : array) {
            list.add(num);
        }
        System.out.println("\nb) Список из массива:");
        System.out.println(list);

        // c) Отсортируйте список по возрастанию
        Collections.sort(list);
        System.out.println("\nc) Отсортированный по возрастанию список:");
        System.out.println(list);

        // d) Отсортируйте список в обратном порядке
        Collections.sort(list, Collections.reverseOrder());
        System.out.println("\nd) Отсортированный в обратном порядке список:");
        System.out.println(list);

        // e) Перемешайте список
        Collections.shuffle(list);
        System.out.println("\ne) Перемешанный список:");
        System.out.println(list);

        // f) Выполните циклический сдвиг на 1 элемент
        // Для циклического сдвига используем Collections.rotate()
        Collections.rotate(list, 1);
        System.out.println("\nf) Список после циклического сдвига на 1 элемент:");
        System.out.println(list);

        // g) Оставьте в списке только уникальные элементы
        Set<Integer> uniqueSet = new LinkedHashSet<>(list);
        List<Integer> uniqueList = new ArrayList<>(uniqueSet);
        System.out.println("\ng) Список с уникальными элементами:");
        System.out.println(uniqueList);

        // h) Оставьте в списке только дублирующиеся элементы
        List<Integer> duplicatesList = new ArrayList<>();
        Map<Integer, Integer> frequencyMap = new HashMap<>();

        // Считаем частоту каждого элемента
        for (Integer num : list) {
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
        }

        // Добавляем элементы, которые встречаются более 1 раза
        for (Integer num : list) {
            if (frequencyMap.get(num) > 1 && !duplicatesList.contains(num)) {
                duplicatesList.add(num);
            }
        }
        System.out.println("\nh) Список с дублирующимися элементами:");
        System.out.println(duplicatesList);

        // i) Из списка получите массив
        Integer[] newArray = list.toArray(new Integer[0]);
        System.out.println("\ni) Массив из списка:");
        for (Integer num : newArray) {
            System.out.print(num + " ");
        }
        System.out.println();

        // j) Посчитайте количество вхождений каждого числа в массив
        System.out.println("\nj) Количество вхождений каждого числа:");
        Map<Integer, Integer> countMap = new HashMap<>();
        for (int num : array) {
            countMap.put(num, countMap.getOrDefault(num, 0) + 1);
        }

        for (Map.Entry<Integer, Integer> entry : countMap.entrySet()) {
            System.out.println("Число " + entry.getKey() + ": " + entry.getValue() + " раз(а)");
        }
    }
}
