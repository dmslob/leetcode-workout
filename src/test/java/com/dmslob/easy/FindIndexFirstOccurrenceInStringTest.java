package com.dmslob.easy;

import org.testng.annotations.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

/**
 * Find the Index of the First Occurrence in a String
 * Given two strings needle and haystack, return the index of the first occurrence of needle in haystack,
 * or -1 if needle is not part of haystack
 * <a href="https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/">Find the Index of the First Occurrence in a String</a>
 */
public class FindIndexFirstOccurrenceInStringTest {

	public int strStr(String haystack, String needle) {
		if (needle.isEmpty()) {
			return 0;
		}
		if (needle.length() > haystack.length()) {
			return -1;
		}
		for (int i = 0; i <= haystack.length() - needle.length(); i++) {
			if (haystack.substring(i, i + needle.length()).equals(needle)) {
				return i;
			}
		}
		return -1;
	}

	@Test
	public void should_find_needle_at_start_of_haystack() {
		// given
		String haystack = "sadbutsad";
		String needle = "sad";
		// when
		int index = strStr(haystack, needle);
		// then
		assertThat(index).isEqualTo(0);
	}

	@Test
	public void should_find_needle_in_middle_of_haystack() {
		// given
		String haystack = "leetcode";
		String needle = "leeto";
		// when
		int index = strStr(haystack, needle);
		// then
		assertThat(index).isEqualTo(-1);
	}

	@Test
	public void should_return_first_occurrence_when_needle_appears_multiple_times() {
		// given
		String haystack = "sadbutsad";
		String needle = "sad";
		// when
		int index = strStr(haystack, needle);
		// then
		assertThat(index).isEqualTo(0);
	}

	@Test
	public void should_return_negative_one_when_needle_not_found() {
		// given
		String haystack = "hello";
		String needle = "xyz";
		// when
		int index = strStr(haystack, needle);
		// then
		assertThat(index).isEqualTo(-1);
	}

	@Test
	public void should_return_zero_when_needle_is_empty() {
		// given
		String haystack = "hello";
		String needle = "";
		// when
		int index = strStr(haystack, needle);
		// then
		assertThat(index).isEqualTo(0);
	}

	@Test
	public void should_return_negative_one_when_needle_longer_than_haystack() {
		// given
		String haystack = "a";
		String needle = "ab";
		// when
		int index = strStr(haystack, needle);
		// then
		assertThat(index).isEqualTo(-1);
	}

	@Test
	public void should_find_single_character_needle() {
		// given
		String haystack = "hello";
		String needle = "l";
		// when
		int index = strStr(haystack, needle);
		// then
		assertThat(index).isEqualTo(2);
	}

	@Test
	public void should_find_needle_equal_to_haystack() {
		// given
		String haystack = "test";
		String needle = "test";
		// when
		int index = strStr(haystack, needle);
		// then
		assertThat(index).isEqualTo(0);
	}

	@Test
	public void should_find_needle_at_end_of_haystack() {
		// given
		String haystack = "aaaa";
		String needle = "aaa";
		// when
		int index = strStr(haystack, needle);
		// then
		assertThat(index).isEqualTo(0);
	}

	@Test
	public void should_find_repeating_pattern_needle() {
		// given
		String haystack = "abcabcabc";
		String needle = "cab";
		// when
		int index = strStr(haystack, needle);
		// then
		assertThat(index).isEqualTo(2);
	}
}
