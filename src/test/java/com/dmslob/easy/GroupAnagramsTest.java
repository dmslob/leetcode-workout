package com.dmslob.easy;

import org.testng.annotations.Test;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class GroupAnagramsTest {

    @Test
    void should_group_anagrams() {
        // given
        var expected = List.of(
                List.of("car", "arc"),
                List.of("brag", "grab"),
                List.of("angel", "glean")
        );
        var words = List.of("angel", "car", "brag", "arc", "glean", "grab");
        // when
        var output = group(words);
        // then
        assertThat(output).isEqualTo(expected);
    }

    List<List<String>> group(List<String> words) {
        var groupedAnagrams = new HashMap<String, List<String>>();
        for (String word : words) {
            var sorted = sortV2(word);
            if (groupedAnagrams.containsKey(sorted)) {
                groupedAnagrams.get(sorted).add(word);
            } else {
                var group = new ArrayList<String>();
                group.add(word);
                groupedAnagrams.put(sorted, group);
            }
        }
        return groupedAnagrams.values().stream().toList();
    }

    String sortV1(String word) {
        return word.chars()
                .sorted()
                .collect(StringBuilder::new,
                        StringBuilder::appendCodePoint,
                        StringBuilder::append)
                .toString();
    }

    String sortV2(String word) {
        return Stream.of(word.split(""))
                .sorted()
                .collect(Collectors.joining());
    }

    String sortV3(String word) {
        var chars = word.toCharArray();
        Arrays.sort(chars);
        return String.copyValueOf(chars);
    }

    String reverse(String str) {
        char[] chars = str.toCharArray();
        int left = 0;
        int right = chars.length - 1;
        while (left < right) {
            char tmp = chars[left];
            chars[left] = chars[right];
            chars[right] = tmp;
            left++;
            right--;
        }
        return String.valueOf(chars);
    }
}
