import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    Calculator calc = new Calculator();

    @Test
    void addsNumbers() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    void subtractsNumbers() {
        assertEquals(6, calc.subtract(10, 4));
    }

    @Test
    void multipliesNumbers() {
        assertEquals(12, calc.multiply(3, 4));
    }

    @Test
    void refusesDivisionByZero() {
        assertThrows(IllegalArgumentException.class, () -> calc.divide(5, 0));
    }
}