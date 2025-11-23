package com.dmslob.array;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.Arrays;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

/**
 * Given an array of citations (each citation is a non-negative integer) of a researcher,
 * write a function to compute the researcher's h-index.
 * https://leetcode.com/problems/h-index/
 */
public class HIndexTest {

    // O(n log n)
    private int findHIndex_1(int[] citations) {
        Arrays.sort(citations);
        int n = citations.length, hIndex = 1;
        for (int i = n - 1; i >= 0; i--) {
            if (citations[i] < hIndex) {
                return hIndex - 1;
            }
            hIndex++;
        }
        return n;
    }

    // O(n)
    private int findHIndex_2(int[] citations) {
        int[] count = new int[citations.length + 1];
        for (int c : citations) {
            if (c <= citations.length) {
                count[c]++;
            } else {
                count[citations.length]++;
            }
        }

        int sum = 0;
        int max = 0;
        for (int i = 0; i < count.length; i++) {
            sum += count[i];
            //we are trying to see if i is answer.
            //already everything before i has less than i citations.
            //so only thing to check is that p >= i where p is
            //total number of papers with i or more citations.
            int p = citations.length - sum + count[i];
            if (i <= p) {
                max = i;
            }
        }
        return max;
    }

    private int findHIndex_3(int[] citations) {
        int n = citations.length;
        int[] count = new int[n + 1];
        for (int c : citations) {
            if (c >= n) {
                count[n]++;
            } else {
                count[c]++;
            }
        }
        int pos = 0;
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j < count[i]; j++) {
                citations[pos] = i;
                pos++;
            }
        }
        int hIndex = 1;
        for (int i = n - 1; i >= 0; i--) {
            if (citations[i] < hIndex) {
                return hIndex - 1;
            }
            hIndex++;
        }
        return n;
    }

    @DataProvider
    public static Object[][] citations() {
        return new Object[][]{
                {new int[]{3, 0, 6, 1, 5, 8}, 3},
                {new int[]{1, 3, 1}, 1},
                {new int[]{0, 1, 1, 1, 1, 6, 7, 8}, 3},
                {new int[]{0, 1, 2, 6, 6, 6, 6, 7}, 5},
                {new int[]{0, 1, 2, 3, 4, 5, 6, 7}, 4},
                {new int[]{0, 1, 1, 1, 3, 6, 7, 8}, 3},
                {new int[]{0, 1, 2, 5, 6}, 2},
                {new int[]{3, 0, 1, 7, 1, 6}, 3}
        };
    }

    @Test(dataProvider = "citations")
    public void should_return_h_index(int[] citations, int expectedHIndex) {
        // when
        var actualHIndex = findHIndex_3(citations);
        // then
        assertThat(actualHIndex)
                .isEqualTo(expectedHIndex);
        // when
        actualHIndex = findHIndex_2(citations);
        // then
        assertThat(actualHIndex)
                .isEqualTo(expectedHIndex);
    }
}
