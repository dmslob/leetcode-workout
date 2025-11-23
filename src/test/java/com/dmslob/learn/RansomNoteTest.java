package com.dmslob.learn;

import org.testng.annotations.Test;

import java.util.HashMap;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

/**
 * 383. Ransom Note
 * Given two strings ransomNote and magazine,
 * return true if ransomNote can be constructed by using the letters from magazine
 * and false otherwise.
 * Each letter in magazine can only be used once in ransomNote.
 */
public class RansomNoteTest {

    // time complexity O(m)
    // space complexity O(k)
    boolean canConstruct(String ransomNote, String magazine) {
        var magazineLetters = new HashMap<Character, Integer>();
        for (int i = 0; i < magazine.length(); i++) {
            char m = magazine.charAt(i);
            int currentCount = magazineLetters.getOrDefault(m, 0);
            magazineLetters.put(m, currentCount + 1);
        }
        for (int i = 0; i < ransomNote.length(); i++) {
            char r = ransomNote.charAt(i);
            int currentCount = magazineLetters.getOrDefault(r, 0);
            if (currentCount == 0) {
                return false;
            }
            magazineLetters.put(r, currentCount - 1);
        }
        return true;
    }

    @Test
    public void should_find_if_can_construct() {
        // given
        var ransomNote = "aa";
        var magazine = "aab";
        // when
        var canConstruct = canConstruct(ransomNote, magazine);
        // then
        assertThat(canConstruct).isTrue();
    }
}
