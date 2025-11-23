package com.dmslob.easy;

import org.testng.annotations.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

/**
 * Given an integer array nums sorted in non-decreasing order,
 * remove the duplicates in-place such that each unique element appears only once.
 * The relative order of the elements should be kept the same.
 * Then return the number of unique elements in nums.
 * <a href="https://leetcode.com/problems/remove-duplicates-from-sorted-array/description/">Remove Duplicates from sorted Array</a>
 */
public class RemoveDuplicatesFromArrayTest {

    public int removeDuplicates(int[] nums) {
        int n = nums.length, k = 0;
        if (n == 0) {
            return k;
        }
        for (int i = 0; i < n - 1; i++) {
            if (nums[i] >= -100 && nums[i] <= 100) {
                if (nums[i] != nums[i + 1]) {
                    nums[k++] = nums[i];
                }
            }
        }
        nums[k++] = nums[n - 1];

        return k;
    }

    public int removeDuplicates2(int[] nums){
        int slow = 0;
        int fast = 0;
        int index = 0;
        while(fast < nums.length){
            while(fast < nums.length && nums[slow] == nums[fast]){
                fast++;
            }
            nums[index++] = nums[slow];
            slow = fast;
        }
        return index;
    }

    @Test
    public void should_remove_duplicates_when_array_sorted() {
        // given
        int[] nums = new int[]{0, 0, 1, 1, 1, 2, 2, 3, 3, 4};
        int expectedNumberUniqueEls = 5;
        // when
        int uniqueEls = removeDuplicates2(nums);
        // then
        assertThat(uniqueEls)
                .isEqualTo(expectedNumberUniqueEls);
    }
}
