package com.dmslob.dynamic;

import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

/**
 * Say that you are a traveler on a 2D grid.
 * You begin in the top-left corner and your goal is to travel to the
 * bottom-right corner. You may only move down or right.
 * *
 * In how many ways you can travel to the goal on a grid with
 * dimensions m * n ?
 * canSum(7, [2, 4, 3, 7]) -> true
 * canSum(7, [2, 3, 6]) -> false
 */
public class GridTravelerTest {

    @Test
    public void should_find_ways_by_brute_force_solution() {
        // given
        int m = 3;
        int n = 3;
        int expectedResult = 6;
        // when
        int result = travel(m, n);

        // then
        assertThat(result).isEqualTo(expectedResult);
    }

    @Test
    public void should_find_ways_by_memo() {
        // given
        int m = 3;
        int n = 3;
        int expectedResult = 6;
        var gridTraveler = new GridTravelerMemo();

        // when
        int result = gridTraveler.travel(m, n);

        // then
        assertThat(result).isEqualTo(expectedResult);
    }

    private static class GridTravelerMemo {
        private final Map<String, Integer> memo = new HashMap<>();

        // O(m * n)
        private Integer travel(Integer m, Integer n) {
            String key = m + "," + n;
            if (memo.containsKey(key)) {
                return memo.get(key);
            }
            if (m == 1 && n == 1) return 1;
            if (m == 0 || n == 0) return 0;

            var result = travel(m - 1, n) + travel(m, n - 1);
            memo.put(key, result);

            return memo.get(key);
        }
    }

    // Brute Force Solution
    // O(2 ^ m + n)
    private int travel(int m, int n) {
        if (m == 1 && n == 1) return 1;
        if (m == 0 || n == 0) return 0;
        return travel(m - 1, n) + travel(m, n - 1);
    }
}
