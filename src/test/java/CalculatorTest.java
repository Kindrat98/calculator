


import org.junit.Test;

import static org.assertj.core.api.Assertions.*;

public class CalculatorTest {

    @Test
    public void shouldAddTwoNumbers() {
        String result = Calculator.calculate("2 + 3");
        assertThat(result).isEqualTo("5");
    }

    @Test
    public void shouldSubtractTwoNumbers() {
        String result = Calculator.calculate("10 - 6");
        assertThat(result).isEqualTo("4");
    }

    @Test
    public void shouldMultiplyTwoNumbers() {
        String result = Calculator.calculate("4 * 5");
        assertThat(result).isEqualTo("20");
    }

    @Test
    public void shouldDivideTwoNumbers() {
        String result = Calculator.calculate("8 / 2");
        assertThat(result).isEqualTo("4");
    }

    @Test
    public void shouldTruncateIntegerDivision() {
        String result = Calculator.calculate("5 / 2");
        assertThat(result).isEqualTo("2");
    }

    @Test
    public void shouldThrowExceptionForInvalidSyntax() {
        Throwable thrown = catchThrowable(() -> Calculator.calculate("5 +"));
        assertThat(thrown)
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("bc exited");
    }

    @Test
    public void shouldThrowExceptionForDivisionByZero() {
        Throwable thrown = catchThrowable(() -> Calculator.calculate("10 / 0"));
        assertThat(thrown)
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("bc exited");
    }

    @Test
    public void shouldHandleLargeNumbers() {
        StringBuilder big = new StringBuilder();
        for (int i = 0; i < 10000; i++) {
            big.append("9");
        }
        String result = Calculator.calculate(big + " + 1");
        assertThat(result).isNotEmpty();
    }
}
