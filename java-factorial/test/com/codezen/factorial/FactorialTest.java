package com.codezen.factorial;

import java.math.BigInteger;

/**
 * Dependency-free test runner for {@link Factorial}. Exits with status 1 if any test fails.
 */
public final class FactorialTest {

    private static int passed = 0;
    private static int failed = 0;

    private FactorialTest() {
    }

    public static void main(String[] args) {
        // factorial(long)
        assertEquals("factorial(0)", 1L, Factorial.factorial(0));
        assertEquals("factorial(1)", 1L, Factorial.factorial(1));
        assertEquals("factorial(2)", 2L, Factorial.factorial(2));
        assertEquals("factorial(5)", 120L, Factorial.factorial(5));
        assertEquals("factorial(10)", 3628800L, Factorial.factorial(10));
        assertEquals("factorial(20)", 2432902008176640000L, Factorial.factorial(20));
        assertThrows("factorial(21) overflows", ArithmeticException.class,
                new Runnable() {
                    public void run() {
                        Factorial.factorial(21);
                    }
                });
        assertThrows("factorial(-1) rejected", IllegalArgumentException.class,
                new Runnable() {
                    public void run() {
                        Factorial.factorial(-1);
                    }
                });
        assertThrows("factorial(Integer.MIN_VALUE) rejected", IllegalArgumentException.class,
                new Runnable() {
                    public void run() {
                        Factorial.factorial(Integer.MIN_VALUE);
                    }
                });

        // factorialBig(BigInteger)
        assertEquals("factorialBig(0)", BigInteger.ONE, Factorial.factorialBig(0));
        assertEquals("factorialBig(1)", BigInteger.ONE, Factorial.factorialBig(1));
        assertEquals("factorialBig(20) matches factorial(20)",
                BigInteger.valueOf(Factorial.factorial(20)), Factorial.factorialBig(20));
        assertEquals("factorialBig(21)",
                new BigInteger("51090942171709440000"), Factorial.factorialBig(21));
        assertEquals("factorialBig(25)",
                new BigInteger("15511210043330985984000000"), Factorial.factorialBig(25));
        assertThrows("factorialBig(-5) rejected", IllegalArgumentException.class,
                new Runnable() {
                    public void run() {
                        Factorial.factorialBig(-5);
                    }
                });

        // Cross-check for every n the long version supports
        for (int n = 0; n <= Factorial.MAX_LONG_INPUT; n++) {
            assertEquals("factorialBig(" + n + ").longValueExact() == factorial(" + n + ")",
                    Factorial.factorial(n), Factorial.factorialBig(n).longValueExact());
        }

        assertEquals("factorialBig(1000) digit count",
                2568, Factorial.factorialBig(1000).toString().length());

        System.out.println();
        System.out.println("Tests run: " + (passed + failed) + ", passed: " + passed + ", failed: " + failed);
        if (failed > 0) {
            System.exit(1);
        }
    }

    private static void assertEquals(String name, Object expected, Object actual) {
        boolean ok = expected == null ? actual == null : expected.equals(actual);
        if (ok) {
            passed++;
            System.out.println("PASS " + name);
        } else {
            failed++;
            System.out.println("FAIL " + name + ": expected " + expected + " got " + actual);
        }
    }

    private static void assertThrows(String name, Class<? extends Throwable> type, Runnable r) {
        try {
            r.run();
        } catch (Throwable t) {
            if (type.isInstance(t)) {
                passed++;
                System.out.println("PASS " + name);
            } else {
                failed++;
                System.out.println("FAIL " + name + ": expected " + type.getName()
                        + " got " + t.getClass().getName());
            }
            return;
        }
        failed++;
        System.out.println("FAIL " + name + ": expected " + type.getName() + " got no exception");
    }
}
