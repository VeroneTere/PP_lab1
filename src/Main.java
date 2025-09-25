import java.util.Scanner;
/**
 * Клас {@code Main} містить головний метод програми.
 * Програма виводить перші N чисел Фібоначчі та обчислює їхню суму.
 */
public class Main {
    /**
     * Точка входу у програму.
     *
     * <p>Алгоритм роботи:
     * <ul>
     *     <li>Зчитує з клавіатури число {@code N} — кількість чисел Фібоначчі.</li>
     *     <li>Послідовно обчислює значення чисел Фібоначчі.</li>
     *     <li>Виводить кожне число у вигляді об'єкта {@link Fibonacci}.</li>
     *     <li>Обчислює та виводить суму перших {@code N} чисел.</li>
     * </ul>
     *
     * @param args аргументи командного рядка (не використовуються)
     */
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Введіть кількість чисел Фібоначі для обчислення суми: ");

        int N = scan.nextInt();
        long suma = 0L;
        long chyslo1 = 0L;
        long chyslo2 = 1L;

        for (int i = 1; i <= N; i++) {
            long dodanok;
            if (i == 1) {
                dodanok = chyslo1;
            } else if (i == 2) {
                dodanok = chyslo2;
            } else {
                long tymchasovyi = chyslo1 + chyslo2;
                chyslo1 = chyslo2;
                chyslo2 = tymchasovyi;
                dodanok = chyslo2;
            }

            Fibonacci fibonacci = new Fibonacci(i, dodanok);
            System.out.println(fibonacci);
            suma += dodanok;
        }

        System.out.println("Після суми " + N + " чисел Фібоначі отримали: " + suma);
        scan.close();
    }
}
