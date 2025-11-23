package com.dmslob.array;

import org.testng.annotations.Test;

import java.util.Arrays;

import static org.assertj.core.api.Assertions.assertThat;

public class UniqueCharsTest {

    @Test
    public void should_be_unique() {
        // given
        String str = "Aabcdef^78";
        // when
        var isUnique = isUniqueChars(str);
        // then
        assertThat(isUnique).isTrue();
    }

    @Test
    public void should_not_be_unique() {
        // given
        String str = "abcdefd";
        // when
        var isUnique = isUniqueChars(str);
        // then
        assertThat(isUnique).isFalse();
    }

    /**
     * We assumed that the character set was ASCII
     * O(n)
     */
    private boolean isUniqueChars(String str) {
        if (str.length() > 128) return false;
        boolean[] char_set = new boolean[128];
        for (int i = 0; i < str.length(); i++) {
            int val = str.charAt(i);
            // Already found this char in string
            if (char_set[val]) {
                return false;
            }
            char_set[val] = true;
        }
        return true;
    }

    @Test
    public void foo() {
        String s = "abcdf";
        int[] letters = new int[128];
        char[] s_array = s.toCharArray();
        for (char c : s_array) {
            letters[c]++;
        }
        System.out.println(Arrays.toString(letters));
    }
}