package com.dmslob.array;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class CommonPrefixTest {

    @DataProvider
    public static Object[][] strings() {
        return new Object[][]{
                {new String[] {"flower", "flow", "flight"}, "fl"},
                {new String[] {"dog", "racecar", "car"}, ""},
                {new String[] {"care", "race", "car"}, ""}
        };
    }

    @Test(dataProvider = "strings")
    public void should_return_longest_common_prefix(String[] strings, String expectedPrefix) {
        // when
        var prefix = longestCommonPrefix(strings);
        // then
        assertThat(prefix).isEqualTo(expectedPrefix);
    }

    private String longestCommonPrefix(String[] strings) {
        if (strings.length == 0) return "";
        var prefix = strings[0];
        for (int i = 1; i < strings.length; i++) {
            while (strings[i].indexOf(prefix) != 0) {
                prefix = prefix.substring(0, prefix.length() - 1);
            }
        }
        return prefix;
    }
}
