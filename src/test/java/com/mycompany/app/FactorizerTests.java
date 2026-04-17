package com.mycompany.app;

import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Order;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertIterableEquals;

// import org.hamcrest.Matchers;
// import static org.hamcrest.Matchers.containsInAnyOrder;
// import static org.hamcrest.MatcherAssert.assertThat;


public class FactorizerTests {

    /**
     * Object under test: reference to singleton instance of (hidden) implementation class.
     */
    private final Factorizer factorizer = Factorizer.getInstance();

    private List<Long> expected, actual;
    private long n;


    @Test
    @Order(100)
    void test100_factorize_case_n_is_0() {
        n = 0L;
        actual = factorizer.factorize(n);
        assertTrue(actual.isEmpty());   // factorize(0) -> empty list
    }

    @Test
    @Order(101)
    void test101_factorize_case_n_is_1() {
        n = 1L;
        actual = factorizer.factorize(n);
        assertTrue(actual.isEmpty());   // factorize(1) -> empty list
    }

    @Test
    @Order(102)
    void test102_factorize_case_n_is_2() {
        n = 2L;
        expected = List.of(2L);
        actual = factorizer.factorize(n);
        assertIterableEquals(expected, actual);   // factorize(2) -> [2]
    }

    @Test
    @Order(103)
    void test103_factorize_case_n_is_3() {
        n = 3L;
        expected = List.of(3L);
        actual = factorizer.factorize(n);
        assertIterableEquals(expected, actual);   // factorize(3) -> [3]
    }

    @Test
    @Order(112)
    void test112_factorize_case_n_is_12() {
        n = 12L;
        expected = List.of(2L, 2L, 3L);    // mind order, could also be [2, 3, 2]
        actual = factorizer.factorize(n);
        assertIterableEquals(expected, actual);
        // 
        // use Hamcrest matcher to compare two lists ignoring order
        // assertThat(expected, Matchers.containsInAnyOrder(actual.toArray()));
    }

    /**
     * Test other regular cases: n=1, n=2, n=3, n=4, n=27, n=65536, n=10952347,
     * n=100000039 (prime number).
     */
    @Test
    @Order(200)
    void test200_factorize_other_regular_cases() {
        //
        Stream.of(
            new Object[]{1L, List.of()},
            new Object[]{2L, List.of(2L)},
            new Object[]{3L, List.of(3L)},
            new Object[]{4L, List.of(2L, 2L)},
            new Object[]{27L, List.of(3L, 3L, 3L)},
            new Object[]{65536L, List.of(2L, 2L, 2L, 2L, 2L, 2L, 2L, 2L, 2L, 2L, 2L, 2L, 2L, 2L, 2L, 2L)},
            new Object[]{10952347L, List.of(7L, 23L, 59L, 1153L)},
            new Object[]{100000039L, List.of(100000039L)}
        )
            .forEach(testCase -> {
                long n = (Long) testCase[0];
                @SuppressWarnings("unchecked")
                List<Long> expected = (List<Long>) testCase[1];
                List<Long> actual = factorizer.factorize(n);
                assertIterableEquals(expected, actual);
            });
    }

    /**
     * Test valid corner cases: n=0, n=2147483646 (MAX_INT-1), n=2147483647 (MAX_INT).
     */
    @Test
    @Order(300)
    void test300_factorize_corner_cases() {
        Stream.of(
            new Object[]{0L, List.of()},
            new Object[]{2147483646L, List.of(2L, 3L, 3L, 7L, 11L, 31L, 151L, 331L)},
            new Object[]{2147483647L, List.of(2147483647L)}  // MAX_INT is prime
        )
            .forEach(testCase -> {
                long n = (Long) testCase[0];
                @SuppressWarnings("unchecked")
                List<Long> expected = (List<Long>) testCase[1];
                List<Long> actual = factorizer.factorize(n);
                assertIterableEquals(expected, actual);
            });
    }

    /**
     * Test (invalid) exception cases: n=-1, n=-10, n=-2147483648 (-MAX_INT).
     * Exception cases that test that method {@code factorize(int n)} throws
     * {@code IllegalArgumentException} with message: "illegal negative parameter: n".
     */
    @Test
    @Order(400)
    void test400_factorize_exception_cases() {
        Stream.of(-1L, -10L, -2147483648L)
            .forEach(n -> {
                try {
                    factorizer.factorize(n);
                    assertTrue(false, "Expected IllegalArgumentException for n=" + n);
                } catch (IllegalArgumentException e) {
                    assertTrue(e.getMessage().contains("negative") || 
                               e.getMessage().contains("illegal"),
                               "Exception message should mention negative parameter");
                }
            });
    }
}