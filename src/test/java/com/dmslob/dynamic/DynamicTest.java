package com.dmslob.dynamic;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class DynamicTest {

    /**
     * Write a function canSum(targetSum, numbers) that takes in
     * targetSum and an array of numbers
     * The function should return a boolean indicating whether
     * it is possible to generate the targetSum using numbers from the array
     */
    @DataProvider
    public static Object[][] can_sum_test_input_by_brute_force() {
        return new Object[][]{
                {7, List.of(3, 4, 5, 9), true},
                {7, List.of(3, 5), false},
                {7, List.of(3, 4, 5, 7), true},
                {8, List.of(6, 4, 5, 9), false},
                {18, List.of(9, 4, 5, 9, 10), true}
        };
    }

    @Test(dataProvider = "can_sum_test_input_by_brute_force")
    public void should_define_if_can_sum_by_brute_force(
            int targetSum, List<Integer> numbers, boolean expectedResult) {
        // when
        var result = canSum(numbers, numbers.size(), targetSum);

        // then
        assertThat(result).isEqualTo(expectedResult);
    }

    private final Map<Integer, Boolean> memo = new HashMap<>();

    // Returns true if there is a subset
    // of set[] with sum equal to given sum
    private boolean canSum(List<Integer> numbers, int n, int targetSum) {
        // Base Cases
        if (targetSum == 0)
            return true;
        if (n == 0)
            return false;
        // If last element is greater than targetSum, then ignore it
        if (numbers.get(n - 1) > targetSum) {
            memo.put(targetSum, canSum(numbers, n - 1, targetSum));
            return memo.get(targetSum);
        }
        /* else, check if targetSum can be obtained by any of the following
         *   (a) including the last element
         *   (b) excluding the last element
         */
        if (canSum(numbers, n - 1, targetSum)) {
            memo.put(targetSum, true);
        } else {
            memo.put(targetSum, canSum(numbers, n - 1, targetSum - numbers.get(n - 1)));
        }
        return memo.get(targetSum);
    }
}
