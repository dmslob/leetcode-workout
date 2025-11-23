package com.dmslob.learn;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

/**
 * 1480. Running Sum of 1d Array
 * Given an array nums.
 * We define a running sum of an array as runningSum[i] = sum(nums[0]...nums[i]).
 * Return the running sum of nums.
 */
public class RunningSumTest {

    @DataProvider
    public Object[][] io_dataProvider() {
        return new Object[][]{
                {
                        new int[]{1, 2, 3, 4}, // input
                        new int[]{1, 3, 6, 10} // expected output
                },
                {
                        new int[]{1, 1, 1, 1, 1}, // input
                        new int[]{1, 2, 3, 4, 5} // expected output
                },
                {
                        new int[]{3, 1, 2, 10, 1}, // input
                        new int[]{3, 4, 6, 16, 17} // expected output
                }
        };
    }

    // time complexity O(n)
    // space complexity O(1)
    int[] sum(int[] nums) {
        int[] results = new int[nums.length];
        results[0] = nums[0];
        for (int i = 1; i < nums.length; i++) {
            results[i] = nums[i] + results[i - 1];

        }
        return results;
    }

    // Overwritten input approach
    // time complexity O(n)
    // space complexity O(1)
    int[] runningSum(int[] nums) {
        for (int i = 1; i < nums.length; i++) {
            nums[i] += nums[i - 1];
        }
        return nums;
    }

    @Test(dataProvider = "io_dataProvider")
    public void should_calculate_runningSum(int[] input, int[] expected) {
        // when
        int[] result = sum(input);
        // then
        assertThat(result).isEqualTo(expected);
        // when
        result = runningSum(input);
        // then
        assertThat(result).isEqualTo(expected);
    }
}
