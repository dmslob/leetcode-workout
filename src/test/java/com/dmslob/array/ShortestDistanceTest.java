package com.dmslob.array;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

/**
 * Given a list of words followed by two words,
 * the task is to find the minimum distance between the given two words in the list of words.
 */
public class ShortestDistanceTest {
    /**
     * Time Complexity: O(N)
     * Auxiliary Space: O(1)
     */
    private int shortestDistance(String[] words, String wordFrom, String wordTo) {
        int d1 = -1, d2 = -1;
        int answer = Integer.MAX_VALUE;

        for (int i = 0; i < words.length; i++) {
            if (words[i].equals(wordFrom))
                d1 = i;
            if (words[i].equals(wordTo))
                d2 = i;
            if (d1 != -1 && d2 != -1)
                //answer = d2 - d1;
                answer = Math.min(answer, Math.abs(d1 - d2));
        }
        return answer;
    }

    @DataProvider
    public static Object[][] words() {
        return new Object[][]{
                {new String[]{"the", "quick", "brown", "fox", "quick"}, "the", "fox", 3},
                {new String[]{"geeks", "for", "geeks", "contribute", "practice"}, "geeks", "practice", 2}
        };
    }

    @Test(dataProvider = "words")
    public void should_return_short_distance(String[] words, String wordFrom, String wordTo, int expectedDistance) {
        // when
        var result = shortestDistance(words, wordFrom, wordTo);
        // then
        assertThat(result).isEqualTo(expectedDistance);
    }
}
