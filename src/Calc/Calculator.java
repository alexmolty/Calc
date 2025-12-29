package Calc;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Calculator {
    public static void main(String[] args) {
        if (args.length != 3) {
            throw new IllegalArgumentException("Invalid number of arguments. Expected 3, got " + args.length);
        }
        BigDecimal a = new BigDecimal(args[0]);
        BigDecimal b = new BigDecimal(args[2]);
        System.out.println(calculate(a, b, args[1]).toPlainString());
    }

    public static BigDecimal calculate(BigDecimal a, BigDecimal b, String operation) {
        BigDecimal result;
        switch (operation) {
            case "+" -> result = a.add(b);
            case "-" -> result = a.subtract(b);
            case "x" -> result = a.multiply(b);
            case "/" -> {
                if (b.compareTo(BigDecimal.ZERO) == 0) {
                    throw new ArithmeticException("Division by zero is not allowed.");
                }
                result = a.divide(b, 10, RoundingMode.HALF_UP);
            }
            default -> throw new IllegalArgumentException("Unsupported operation: " + operation);
        }
        return normalize(result);
    }

    private static BigDecimal normalize(BigDecimal result) {
        BigDecimal stripped = result.stripTrailingZeros();
        if (stripped.scale() < 0) {
            return stripped.setScale(0, RoundingMode.UNNECESSARY);
        }
        return stripped;
    }
}
