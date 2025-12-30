package Factorial;

import java.math.BigInteger;

public class Factorial {
    static void main() {
        int value = 12;

        int res1 = factorialInteger(value);
        System.out.printf("!%d = %d\r\n", value, res1);

        BigInteger res2 = factorialBigInteger(value);
        System.out.printf("!%d = %s\r\n", value, res2);
    }

    public static int factorialInteger(int n) {
        if(n < 0){
            throw new IllegalArgumentException("n must be >= 0");
        }
        int res = 1;
        for (int i = 1; i <= n; i++) {
            if(Integer.MAX_VALUE / i < res) {
                throw new ArithmeticException("Int overflow");
            }
            res *= i;
        }
        return res;
    }

    public static BigInteger factorialBigInteger(int n) {
        if(n < 0){
            throw new IllegalArgumentException("n must be >= 0");
        }
        BigInteger result = BigInteger.ONE;
        for (int i = 1; i <= n; i++) {
            result = result.multiply(BigInteger.valueOf(i));
        }
        return result;
    }

}
