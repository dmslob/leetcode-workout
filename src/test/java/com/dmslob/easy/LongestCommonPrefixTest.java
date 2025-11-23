package com.dmslob.easy;

import org.testng.annotations.Test;

import java.util.Arrays;

import static org.assertj.core.api.Assertions.assertThat;

public class LongestCommonPrefixTest {

    public String longestCommonPrefix(String[] strs) {
        int size = strs.length;
        if (size == 0)
            return "";
        if (size == 1)
            return strs[0];
        Arrays.sort(strs);
        /* find the minimum length from first and last string */
        int end = Math.min(strs[0].length(), strs[size - 1].length());
        /* find the common prefix between the first and last string */
        int i = 0;
        while (i < end && strs[0].charAt(i) == strs[size - 1].charAt(i))
            i++;
        String pre = strs[0].substring(0, i);
        return pre;
    }

    @Test
    public void should_find_the_longest_common_prefix() {
        // given
        String[] input = {"flower", "flow", "flight"};
        // when
        var longestCommonPrefix = longestCommonPrefix(input);
        // then
        assertThat(longestCommonPrefix).isEqualTo("fl");
    }
}
