package com.dmslob.array;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class SumNumbersTest {

    /*
     * Problem: Given a sorted array of integers,
     * we need to see if there are two numbers
     * in it such that their sum is equal to a specific value.
     * For example, if our input array is [1, 1, 2, 3, 4, 6, 8, 9]
     * and the target value is 11, then our method should return true.
     * However, if the target value is 20, it should return false.
     */
    private boolean findSum(List<Integer> integers, int targetValue) {
        int left = 0;
        int right = integers.size() - 1;
        while (left < right) {
            int sum = integers.get(left) + integers.get(right);
            if (sum == targetValue) {
                return true;
            } else if (sum < targetValue) {
                left++;
            } else {
                right--;
            }
        }
        return false;
    }

    @DataProvider
    public static Object[][] two_sum_test_data() {
        return new Object[][]{
                {11, true}, {20, false}
        };
    }

    @Test(dataProvider = "two_sum_test_data")
    public void should_check_if_two_numbers_sum(int targetValue, boolean expectedResult) {
        // given
        var integers = List.of(1, 1, 2, 3, 4, 6, 8, 9);
        // when
        var isTwoNumbers = findSum(integers, targetValue);
        // then
        assertThat(isTwoNumbers).isEqualTo(expectedResult);
    }
}
