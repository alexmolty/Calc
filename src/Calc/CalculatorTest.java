package Calc;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private void assertCalculation(String a, String b, String operation, String expected) {
        BigDecimal result = Calculator.calculate(new BigDecimal(a), new BigDecimal(b), operation);
        assertEquals(new BigDecimal(expected), result);
    }

    @Test
    @DisplayName("Тест сложения")
    void calculateAddition() {
        assertCalculation("10", "5", "+", "15");
        assertCalculation("10.5", "15.5", "+", "26");
        assertCalculation("0.1", "0.2", "+", "0.3");
    }

    @Test
    @DisplayName("Тест вычитания")
    void calculateSubtraction() {
        assertCalculation("5", "2", "-", "3");
        assertCalculation("10.5", "50.5", "-", "-40");
        assertCalculation("0.4", "0.2", "-", "0.2");
    }

    @Test
    @DisplayName("Тест умножения")
    void calculateMultiplication() {
        assertCalculation("2.5", "4", "x", "10");
        assertCalculation("10.5", "15.3", "x", "160.65");
        assertCalculation("0.1", "0.2", "x", "0.02");
    }

    @Test
    @DisplayName("Тест деления")
    void calculateDivision() {
        assertCalculation("10", "2", "/", "5");
        assertCalculation("10.5", "5", "/", "2.1");
        assertCalculation("0.1", "0.2", "/", "0.5");
    }

    @Test
    @DisplayName("Тест деления на ноль")
    void calculateDivisionByZero() {
        BigDecimal a1 = new BigDecimal("10");
        BigDecimal b1 = new BigDecimal("0");

        assertThrows(ArithmeticException.class, () -> Calculator.calculate(a1, b1, "/"));
    }

    @Test
    @DisplayName("Тест сложных случаев")
    void calculateComplexCases() {
        // 1. Деление 1 на 3 (периодическая дробь)
        assertCalculation("1", "3", "/", "0.3333333333");

        // 2. Большие числа
        assertCalculation("1000000000000000", "1000000000000000", "x", "1000000000000000000000000000000");

        // 3. Очень маленькие числа
        assertCalculation("0.0000000001", "0.0000000001", "x", "0.00000000000000000001");

        // 4. Округление при делении (1/7)
        assertCalculation("1", "7", "/", "0.1428571429");

        // 5. Числа, приводящие к целому после деления
        assertCalculation("1", "0.5", "/", "2");
    }
}