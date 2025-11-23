package com.dmslob.learn;

import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

/**
 * 412. Fizz Buzz
 * Given an integer n, return a string array answer (1-indexed) where:
 * answer[i] == "FizzBuzz" if 'i' is divisible by 3 and 5.
 * answer[i] == "Fizz" if 'i' is divisible by 3.
 * answer[i] == "Buzz" if 'i' is divisible by 5.
 * answer[i] == i (as a string) if none of the above conditions are true.
 */
public class FizzBuzzTest {

    // time complexity O(n)
    // space complexity O(1)
    List<String> fizzBuzzBruteForce(int n) {
        List<String> result = new ArrayList<>(n);
        for (int i = 1; i <= n; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                result.add("FizzBuzz");
            } else if (i % 3 == 0) {
                result.add("Fizz");
            } else if (i % 5 == 0) {
                result.add("Buzz");
            } else {
                result.add(String.valueOf(i));
            }
        }
        return result;
    }

    // time complexity O(n)
    // space complexity O(1)
    List<String> fizzBuzz(int n) {
        List<String> result = new ArrayList<>(n);
        for (int i = 1; i <= n; i++) {
            String currentFizzBuzz = "";
            if (i % 3 == 0) {
                currentFizzBuzz += "Fizz";
            }
            if (i % 5 == 0) {
                currentFizzBuzz += "Buzz";
            }
            if (currentFizzBuzz.isEmpty()) {
                currentFizzBuzz += String.valueOf(i);
            }
            result.add(currentFizzBuzz);
        }
        return result;
    }

    @Test
    public void should_test_fizz_buzz() {
        // given
        int n = 3;
        var expected = List.of("1", "2", "Fizz");
        // when
        List<String> actualResult = fizzBuzzBruteForce(n);
        // then
        assertThat(actualResult).isEqualTo(expected);
        // when
        actualResult = fizzBuzz(n);
        // then
        assertThat(actualResult).isEqualTo(expected);
    }
}
