package com.dmslob.easy;

import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

/**
 * <p>
 * Given an array nums of size n, return the majority element.
 * The majority element is the element that appears more than ⌊n / 2⌋ times.
 * You may assume that the majority element always exists in the array.
 * </p>
 * </br>
 * <p>
 * Example 1:
 * Input: nums = [3,2,3],
 * Output: 3
 * </p></br>
 * <p>
 * Example 2:
 * Input: nums = [2,2,1,1,1,2,2],
 * Output: 2
 * </p>
 *
 * @see <a href="https://leetcode.com/problems/majority-element/description/">Majority element</a>
 */
public class MajorityElementTest {

    public int majorityElement(int[] nums) {
        Map<Integer, Integer> majorMap = new HashMap<>();
        for (int num : nums) {
            majorMap.put(num, majorMap.getOrDefault(num, 0) + 1);
        }
        int majorElement = 0;
        int maxMajority = 0;
        for (Map.Entry<Integer, Integer> entry : majorMap.entrySet()) {
            int currElement = entry.getKey();
            int majority = entry.getValue();
            if (majority > maxMajority) {
                maxMajority = majority;
                majorElement = currElement;
            }
        }
        return majorElement;
    }

    public int majorityElement_v2(int[] nums) {
        int candidate = nums[0];
        int count = 1;
        for (int i = 1; i < nums.length; i++) {
            if (count == 0) {
                candidate = nums[i];
            }
            count += (nums[i] == candidate) ? 1 : -1;
        }
        count = 0;
        for (int num : nums) {
            if (num == candidate) {
                count++;
            }
        }
        if (count > nums.length / 2) {
            return candidate;
        } else {
            throw new IllegalArgumentException("No majority element found");
        }
    }

    @Test
    public void should_define_if_number_is_palindrome() {
        // given
        int[] nums = new int[]{1, 2, 2, 4, 5, 2, 2};
        // when
        int result = majorityElement(nums);
        // then
        assertThat(result).isEqualTo(2);
        // when
        result = majorityElement_v2(nums);
        // then
        assertThat(result).isEqualTo(2);
    }
}
