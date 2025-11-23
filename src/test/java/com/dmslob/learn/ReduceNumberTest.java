package com.dmslob.learn;

import org.testng.annotations.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

/**
 * 1342. Number of Steps to Reduce a Number to Zero
 * Given an integer num, return the number of steps to reduce it to zero.
 * In one step, if the current number is even, you have to divide it by 2,
 * otherwise, you have to subtract 1 from it.
 */
public class ReduceNumberTest {

    // time complexity O(log^n)
    // space complexity O(1)
    int count(int n) {
        int steps = 0;
        while (n > 0) {
            if (n % 2 == 0) {
                n /= 2;
            } else {
                n--;
            }
            steps++;
        }
        return steps;
    }

    // time complexity O(log^n)
    // space complexity O(1)
    int countWithBit(int n) {
        int steps = 0;
        while (n > 0) {
            // n % 2 ?
            if ((n & 1) == 0) {
                n >>= 1; // num /= 2
            } else {
                n--;
            }
            steps++;
        }
        return steps;
    }

    @Test
    public void should_reduce_number() {
        // given
        int n = 14;
        int expectedSteps = 6;
        // when
        int steps = count(n);
        // then
        assertThat(steps).isEqualTo(expectedSteps);
        // when
        steps = countWithBit(n);
        // then
        assertThat(steps).isEqualTo(expectedSteps);
    }
}
