/** Integer arithmetic; division truncates toward zero, as specified by Java. */
public class Calculator {
    public int add(int a, int b) {
        return a + b;
    }

    public int dif(int a, int b) {
        return a - b;
    }

    /** @throws ArithmeticException if b is zero */
    public int div(int a, int b) {
        return a / b;
    }

    public int times(int a, int b) {
        return a * b;
    }

    /** Evaluates the individual example (12 + 8) * 3 - 18 / 2 = 51. */
    public int solver() {
        return dif(times(add(12, 8), 3), div(18, 2));
    }
}
