import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {
    private final Calculator calculator = new Calculator();
    @Test void add() {
        assertEquals(7, calculator.add(3, 4));
        assertEquals(-2, calculator.add(-5, 3));
        assertEquals(0, calculator.add(0, 0));
    }
    @Test void dif() {
        assertEquals(5, calculator.dif(9, 4));
        assertEquals(-5, calculator.dif(4, 9));
        assertEquals(0, calculator.dif(-3, -3));
    }
    @Test void div() {
        assertEquals(4, calculator.div(20, 5));
        assertEquals(2, calculator.div(7, 3));
        assertEquals(-2, calculator.div(-7, 3));
        assertEquals(0, calculator.div(0, 5));
        assertThrows(ArithmeticException.class, () -> calculator.div(1, 0));
    }
    @Test void times() {
        assertEquals(12, calculator.times(3, 4));
        assertEquals(-12, calculator.times(-3, 4));
        assertEquals(0, calculator.times(0, 4));
    }
    @Test void solver() { assertEquals(51, calculator.solver()); }
}
