import java.util.*;

// Класс Human с реализацией Comparable
class Human implements Comparable<Human> {
    private String firstName;
    private String lastName;
    private int age;

    public Human(String firstName, String lastName, int age) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
    }

    // Геттеры
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public int getAge() { return age; }

    // Реализация Comparable (сравнение по фамилии, затем по имени, затем по возрасту)
    @Override
    public int compareTo(Human other) {
        int lastNameCompare = this.lastName.compareTo(other.lastName);
        if (lastNameCompare != 0) {
            return lastNameCompare;
        }

        int firstNameCompare = this.firstName.compareTo(other.firstName);
        if (firstNameCompare != 0) {
            return firstNameCompare;
        }

        return Integer.compare(this.age, other.age);
    }

    // Переопределение equals и hashCode для корректной работы HashSet
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Human human = (Human) o;
        return age == human.age &&
               Objects.equals(firstName, human.firstName) &&
               Objects.equals(lastName, human.lastName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstName, lastName, age);
    }

    @Override
    public String toString() {
        return lastName + " " + firstName + " (" + age + " лет)";
    }
}

// Компаратор для сравнения только по фамилии
class HumanComparatorByLastName implements Comparator<Human> {
    @Override
    public int compare(Human h1, Human h2) {
        return h1.getLastName().compareTo(h2.getLastName());
    }
}

public class Main {
    public static void main(String[] args) {
        // Создаем список объектов Human
        List<Human> humanList = Arrays.asList(
            new Human("Иван", "Петров", 25),
            new Human("Мария", "Иванова", 30),
            new Human("Алексей", "Сидоров", 22),
            new Human("Ольга", "Петрова", 28),
            new Human("Иван", "Петров", 25), // Дубликат
            new Human("Дмитрий", "Иванов", 35)
        );

        System.out.println("Исходный список:");
        humanList.forEach(System.out::println);
        System.out.println();

        // a) HashSet
        System.out.println("a) HashSet:");
        Set<Human> hashSet = new HashSet<>(humanList);
        hashSet.forEach(System.out::println);
        System.out.println();

        // b) LinkedHashSet
        System.out.println("b) LinkedHashSet:");
        Set<Human> linkedHashSet = new LinkedHashSet<>(humanList);
        linkedHashSet.forEach(System.out::println);
        System.out.println();

        // c) TreeSet (использует Comparable из класса Human)
        System.out.println("c) TreeSet (с Comparable):");
        Set<Human> treeSet = new TreeSet<>(humanList);
        treeSet.forEach(System.out::println);
        System.out.println();

        // d) TreeSet с компаратором HumanComparatorByLastName
        System.out.println("d) TreeSet с компаратором по фамилии:");
        Set<Human> treeSetByLastName = new TreeSet<>(new HumanComparatorByLastName());
        treeSetByLastName.addAll(humanList);
        treeSetByLastName.forEach(System.out::println);
        System.out.println();

        // e) TreeSet с анонимным компаратором по возрасту
        System.out.println("e) TreeSet с анонимным компаратором по возрасту:");
        Set<Human> treeSetByAge = new TreeSet<>(new Comparator<Human>() {
            @Override
            public int compare(Human h1, Human h2) {
                return Integer.compare(h1.getAge(), h2.getAge());
            }
        });
        treeSetByAge.addAll(humanList);
        treeSetByAge.forEach(System.out::println);
        System.out.println();
// f) Анализ результатов
        System.out.println("f) Анализ результатов:");
        System.out.println("""
            Отличия разных реализаций Set:

            1. HashSet:
               - Не сохраняет порядок элементов
               - Удаляет дубликаты (на основе equals() и hashCode())
               - Быстрый доступ O(1) в среднем случае
               - В выводе: порядок произвольный, дубликаты удалены

            2. LinkedHashSet:
               - Сохраняет порядок ВСТАВКИ элементов
               - Удаляет дубликаты
               - Немного медленнее HashSet из-за поддержки связного списка
               - В выводе: порядок как в исходном списке (без дубликатов)

            3. TreeSet с Comparable:
               - Автоматически сортирует элементы (естественный порядок)
               - Удаляет дубликаты
               - Использует compareTo() для сравнения
               - В выводе: отсортировано по фамилии, затем имени, затем возрасту

            4. TreeSet с HumanComparatorByLastName:
               - Сортирует ТОЛЬКО по фамилии
               - Если фамилии одинаковые - считает объекты равными (удаляет дубликаты)
               - В выводе: только по одному человеку на каждую фамилию

            5. TreeSet с анонимным компаратором по возрасту:
               - Сортирует только по возрасту
               - Если возраст одинаковый - считает объекты равными
               - В выводе: отсортировано по возрасту, удалены люди с одинаковым возрастом
            """);
    }
}
