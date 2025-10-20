import java.util.Iterator;
import java.util.NoSuchElementException;

// Класс для генерации простых чисел
class PrimesGenerator implements Iterator<Integer> {
    private final int count; // Количество простых чисел для генерации
    private int generated; // Количество уже сгенерированных чисел
    private int current; // Текущее число для проверки на простоту

    // Конструктор
    public PrimesGenerator(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("Количество чисел должно быть положительным");
        }
        this.count = n;
        this.generated = 0;
        this.current = 2; // Начинаем с первого простого числа
    }

    // Проверяет, есть ли следующее простое число
    @Override
    public boolean hasNext() {
        return generated < count;
    }

    // Возвращает следующее простое число
    @Override
    public Integer next() {
        if (!hasNext()) {
            throw new NoSuchElementException("Все простые числа уже сгенерированы");
        }

        // Ищем следующее простое число
        while (!isPrime(current)) {
            current++;
        }

        int prime = current;
        current++;
        generated++;
        return prime;
    }

    // Вспомогательный метод для проверки числа на простоту
    private boolean isPrime(int number) {
        if (number < 2) return false;
        if (number == 2) return true;
        if (number % 2 == 0) return false;

        // Проверяем делители до квадратного корня из числа
        for (int i = 3; i * i <= number; i += 2) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }
}

// Проверочный класс
public class PrimesGeneratorTest {
    public static void main(String[] args) {
        int N = 10; // Количество простых чисел для вывода

        System.out.println("Первые " + N + " простых чисел:");

        // Создаем генератор
        PrimesGenerator generator = new PrimesGenerator(N);

        // Выводим в прямом порядке
        System.out.print("Прямой порядок: ");
        int[] primes = new int[N];
        for (int i = 0; i < N; i++) {
            primes[i] = generator.next();
            System.out.print(primes[i]);
            if (i < N - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();

        // Выводим в обратном порядке
        System.out.print("Обратный порядок: ");
        for (int i = N - 1; i >= 0; i--) {
            System.out.print(primes[i]);
            if (i > 0) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }
}
