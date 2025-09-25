/**
 * Клас {@code Fibonacci} описує число Фібоначчі з його порядковим номером
 * та відповідним значенням.
 *
 * <p>Використовується для представлення кожного елемента послідовності
 * під час обчислення у {@link Main}.
 */
public class Fibonacci {
    /** Порядковий номер числа Фібоначчі (наприклад, 1, 2, 3 ...). */
    private int nomer;

    /** Значення числа Фібоначчі для даного номера. */
    private long znachenia;

    /**
     * Конструктор створює об'єкт {@code Fibonacci}.
     *
     * @param nomer порядковий номер у послідовності
     * @param znachenia значення числа Фібоначчі для цього номера
     */
    public Fibonacci(int nomer, long znachenia) {
        this.nomer = nomer;
        this.znachenia = znachenia;
    }

    /**
     * Повертає порядковий номер числа Фібоначчі.
     *
     * @return номер елемента у послідовності
     */
    public int getNomer() {
        return nomer;
    }

    /**
     * Повертає значення числа Фібоначчі.
     *
     * @return значення числа Фібоначчі
     */
    public long getZnachenia() {
        return znachenia;
    }

    /**
     * Формує рядкове представлення числа Фібоначчі.
     *
     * @return текст у форматі: {@code "Ф(n) має значення: x"}
     */
    public String toString() {
        return "Ф(" + this.nomer + ") має значення: " + this.znachenia;
    }
}
