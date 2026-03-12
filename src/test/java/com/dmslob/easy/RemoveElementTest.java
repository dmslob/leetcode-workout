package com.dmslob.easy;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import java.util.Arrays;

import org.testng.annotations.Test;

public class RemoveElementTest {
	/**
	 * Given an integer array nums and an integer val, remove all occurrences of val in nums in-place.
	 * The order of the elements may be changed. Then return the number of elements in nums which are not equal to val.
	 * Consider the number of elements in nums which are not equal to val be k, to get accepted, you need to do the following things:
	 * Change the array nums such that the first k elements of nums contain the elements which are not equal to val.
	 * The remaining elements of nums are not important as well as the size of nums. Return k.
	 * <a href="https://leetcode.com/problems/remove-element/">Remove element</a>
	 */
	public int removeElement(int[] nums, int val) {
		int n = nums.length, k = 0;
		for (int i = 0; i < n; i++) {
			if (nums[i] != val) {
				nums[k++] = nums[i];
			}
		}
		return k;
	}

	@Test
	public void should_remove_matching_elements_from_array() {
		// given
		int[] nums = new int[] {3, 2, 2, 3};
		// when
		int k = removeElement(nums, 3);
		// then
		assertThat(k).isEqualTo(2);
		assertThat(Arrays.copyOf(nums, k)).isEqualTo(new int[] {2, 2});
	}

	@Test
	public void should_return_zero_for_empty_array() {
		// given
		int[] nums = new int[] {};
		// when
		int k = removeElement(nums, 1);
		// then
		assertThat(k).isEqualTo(0);
		assertThat(Arrays.copyOf(nums, k)).isEqualTo(new int[] {});
	}

	@Test
	public void should_return_zero_when_all_elements_match_value() {
		// given
		int[] nums = new int[] {7, 7, 7};
		// when
		int k = removeElement(nums, 7);
		// then
		assertThat(k).isEqualTo(0);
		assertThat(Arrays.copyOf(nums, k)).isEqualTo(new int[] {});
	}

	@Test
	public void should_keep_all_elements_when_value_not_present() {
		// given
		int[] nums = new int[] {1, 2, 3, 4};
		// when
		int k = removeElement(nums, 9);
		// then
		assertThat(k).isEqualTo(4);
		assertThat(Arrays.copyOf(nums, k)).isEqualTo(new int[] {1, 2, 3, 4});
	}

	@Test
	public void should_compact_array_when_value_appears_multiple_times_in_between_kept_values() {
		// given
		int[] nums = new int[] {0, 1, 2, 2, 3, 0, 4, 2};
		// when
		int k = removeElement(nums, 2);
		// then
		assertThat(k).isEqualTo(5);
		assertThat(Arrays.copyOf(nums, k)).isEqualTo(new int[] {0, 1, 3, 0, 4});
	}

	@Test
	public void should_return_zero_when_single_element_matches_value() {
		// given
		int[] nums = new int[] {5};
		// when
		int k = removeElement(nums, 5);
		// then
		assertThat(k).isEqualTo(0);
		assertThat(Arrays.copyOf(nums, k)).isEqualTo(new int[] {});
	}

	@Test
	public void should_keep_single_element_when_it_does_not_match_value() {
		// given
		int[] nums = new int[] {5};
		// when
		int k = removeElement(nums, 7);
		// then
		assertThat(k).isEqualTo(1);
		assertThat(Arrays.copyOf(nums, k)).isEqualTo(new int[] {5});
	}
}
