package com.dmslob.dynamic;

import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class FibTest {

    @Test
    public void should_find_fibonacci_by_force_brute() {
        // given
        long n = 10L;
        long expectedResult = 55L;
        // when
        var result = fib(n);
        // then
        assertThat(result).isEqualTo(expectedResult);
    }

    @Test
    public void should_find_fibonacci_by_memo() {
        // given
        Long n = 10L;
        Long expectedResult = 55L;
        var fibMemo = new FibMemo();
        // when
        var result = fibMemo.find(n);
        // then
        assertThat(result).isEqualTo(expectedResult);
    }

    /*
     * We use here memoization
     * Key is the arg of fn, value is the return value
     * O(n)
     */
    private static class FibMemo {
        private final Map<Long, Long> memo = new HashMap<>();

        private Long find(Long n) {
            if (memo.containsKey(n)) {
                return memo.get(n);
            }
            if (n <= 2L) return 1L;

            var result = find(n - 1) + find(n - 2);
            memo.put(n, result);

            return memo.get(n);
        }
    }

    @Test
    public void should_find_fibonacci_by_tabulation() {
        // given
        int n = 10;
        int expectedResult = 55;
        // when
        var result = fibTab(n);
        // then
        assertThat(result).isEqualTo(expectedResult);
    }

    private int fibTab(int n) {
        int[] table = new int[n + 1];
        table[1] = 1;

        for (int i = 0; i < n; i++) {
            table[i + 1] += table[i];
            if (i != n - 1) {
                table[i + 2] += table[i];
            }
        }

        return table[n];
    }

    // not optimized O(2^n)
    private long fib(long n) {
        if (n <= 2L) return 1;
        return fib(n - 1) + fib(n - 2);
    }
}
