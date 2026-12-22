package com.codezen.factorial;

import java.math.BigInteger;

/**
 * Factorial utilities: a fast {@code long} version for small inputs and an
 * arbitrary-precision {@link BigInteger} version.
 */
public final class Factorial {

    /** Largest n for which n! fits in a {@code long} (20! = 2432902008176640000). */
    public static final int MAX_LONG_INPUT = 20;

    private Factorial() {
    }

    /**
     * Computes n! as a {@code long}.
     *
     * @throws IllegalArgumentException if n is negative
     * @throws ArithmeticException if n > {@link #MAX_LONG_INPUT}
     */
    public static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be non-negative: " + n);
        }
        if (n > MAX_LONG_INPUT) {
            throw new ArithmeticException("n! overflows long for n > 20: " + n);
        }
        long result = 1L;
        for (int i = 2; i <= n; i++) {
            result = Math.multiplyExact(result, i);
        }
        return result;
    }

    /**
     * Computes n! as a {@link BigInteger} (iterative, no recursion).
     *
     * @throws IllegalArgumentException if n is negative
     */
    public static BigInteger factorialBig(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be non-negative: " + n);
        }
        BigInteger result = BigInteger.ONE;
        for (int i = 2; i <= n; i++) {
            result = result.multiply(BigInteger.valueOf(i));
        }
        return result;
    }

    public static void main(String[] args) {
        String usage = "Usage: java com.codezen.factorial.Factorial <non-negative integer>";
        if (args.length < 1) {
            System.err.println(usage);
            System.exit(2);
            return;
        }
        int n;
        try {
            n = Integer.parseInt(args[0].trim());
        } catch (NumberFormatException e) {
            System.err.println("Invalid number: " + args[0]);
            System.err.println(usage);
            System.exit(2);
            return;
        }
        if (n < 0) {
            System.err.println("n must be non-negative: " + n);
            System.err.println(usage);
            System.exit(2);
            return;
        }
        System.out.println(factorialBig(n));
    }
}
