# java-factorial

A small, dependency-free Java (8+) factorial utility.

- `Factorial.factorial(int n)` returns `n!` as a `long` for `0 <= n <= 20`; throws `IllegalArgumentException` for negative input and `ArithmeticException` for `n > 20` (overflow).
- `Factorial.factorialBig(int n)` returns `n!` as a `BigInteger` for any non-negative `n` (iterative, no recursion).

## Build and test

From the `java-factorial/` directory:

```
javac -d out src/com/codezen/factorial/Factorial.java test/com/codezen/factorial/FactorialTest.java
java -cp out com.codezen.factorial.FactorialTest
```

The test runner prints `PASS`/`FAIL` per case and exits nonzero if any test fails.

## Run

```
java -cp out com.codezen.factorial.Factorial 25
```
