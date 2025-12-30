package Factorial;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Тесты для вычисления факториала")
class FactorialTest {

    @Test
    @DisplayName("Вычисление факториала (тип int)")
    void factorialInteger() {
        assertEquals(1, Factorial.factorialInteger(0));
        assertEquals(1, Factorial.factorialInteger(1));
        assertEquals(120, Factorial.factorialInteger(5));
        assertEquals(479001600, Factorial.factorialInteger(12));
    }

    @Test
    @DisplayName("Исключения при вычислении факториала (тип int)")
    void factorialIntegerExceptions() {
        assertThrows(IllegalArgumentException.class, () -> Factorial.factorialInteger(-1));
        assertThrows(ArithmeticException.class, () -> Factorial.factorialInteger(13));
    }

    @Test
    @DisplayName("Вычисление факториала (тип BigInteger)")
    void factorialBigInteger() {
        assertEquals(java.math.BigInteger.ONE, Factorial.factorialBigInteger(0));
        assertEquals(java.math.BigInteger.ONE, Factorial.factorialBigInteger(1));
        assertEquals(new java.math.BigInteger("120"), Factorial.factorialBigInteger(5));
        assertEquals(new java.math.BigInteger("2432902008176640000"), Factorial.factorialBigInteger(20));
    }

    @Test
    @DisplayName("Исключения при вычислении факториала (тип BigInteger)")
    void factorialBigIntegerExceptions() {
        assertThrows(IllegalArgumentException.class, () -> Factorial.factorialBigInteger(-1));
    }
}