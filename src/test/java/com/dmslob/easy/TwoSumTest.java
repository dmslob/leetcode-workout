package com.dmslob.easy;

import org.testng.annotations.Test;

import java.util.HashMap;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

/**
 * Given an array of integers nums and an integer target,
 * return indices of the two numbers such that they add up to target.
 * You may assume that each input would have exactly one solution,
 * and you may not use the same element twice.
 * <a href="https://leetcode.com/problems/two-sum/">Two Sum</a>
 */
public class TwoSumTest {

    @Test
    public void should_return_indices_of_two_numbers() {
        // given
        int target = 6;
        var nums = new int[]{3, 2, 4};
        var expectedIndices = new int[]{1, 2};
        // when
        var indices = twoSum(nums, target);
        // then
        assertThat(indices).isEqualTo(expectedIndices);
    }

    public int[] twoSum(int[] nums, int target) {
        if (nums.length < 2)
            return new int[]{};
        var numToIndexMap = new HashMap<Integer, Integer>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (numToIndexMap.containsKey(complement)) {
                return new int[]{numToIndexMap.get(complement), i};
            }
            numToIndexMap.put(nums[i], i);
        }
        return new int[]{}; // No solution found
    }
}
