package com.dmslob.easy;

import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

public class PalindromeTest {

    boolean isPalindrome(int n) {
        int r, sum = 0, temp;
        temp = n;
        while (n > 0) {
            r = n % 10;
            sum = (sum * 10) + r;
            n = n / 10;
        }
        return temp == sum;
    }

    @Test
    public void should_define_if_number_is_palindrome() {
        // given
        int a = 121;
        // when
        var isPalindrome = isPalindrome(a);
        // then
        assertTrue(isPalindrome);
    }

    boolean isStringPalindrome(String s) {
        char[] chars = s.toCharArray();
        int n = s.length();
        int left = 0;
        int right = n - 1;
        while (left < right) {
            if (!Character.isAlphabetic(chars[left])) {
                left++;
                continue;
            }
            if (!Character.isAlphabetic(chars[right])) {
                right--;
                continue;
            }
            if (Character.toLowerCase(chars[left]) != Character.toLowerCase(chars[right])) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    @Test
    public void should_define_if_string_is_palindrome() {
        // given
        var s = "A man, a plan, a canal: Panama";
        // when
        var isStringPalindrome = isStringPalindrome(s);
        // then
        assertTrue(isStringPalindrome);
    }
}
