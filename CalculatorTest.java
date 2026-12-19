public class CalculatorTest {
    public static void main(String[] args) {
        assertEquals(7, Calculator.calculate(5, "+", 2));
        assertEquals(3, Calculator.calculate(5, "-", 2));
        assertEquals(10, Calculator.calculate(5, "*", 2));
        assertEquals(2.5, Calculator.calculate(5, "/", 2));
        assertThrows(() -> Calculator.calculate(5, "/", 0));
        assertThrows(() -> Calculator.calculate(5, "%", 2));
        System.out.println("All calculator tests passed.");
    }

    private static void assertEquals(double expected, double actual) {
        if (Double.compare(expected, actual) != 0) {
            throw new AssertionError("Expected " + expected + " but got " + actual);
        }
    }

    private static void assertThrows(Runnable operation) {
        try {
            operation.run();
        } catch (IllegalArgumentException exception) {
            return;
        }
        throw new AssertionError("Expected IllegalArgumentException");
    }
}
