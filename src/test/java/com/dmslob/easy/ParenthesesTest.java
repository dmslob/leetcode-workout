package com.dmslob.easy;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.ArrayDeque;
import java.util.Deque;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class ParenthesesTest {

    @DataProvider
    public static Object[][] input_data() {
        return new Object[][]{
                {"()[]{}", true},
                {"([{}])", true},
                {")(", false},
                {")({})", false},
        };
    }

    @Test(dataProvider = "input_data")
    void should_validate_parentheses(String input, boolean expected) {
        // when
        var actual = isValid(input);
        // then
        assertThat(actual).isEqualTo(expected);
    }

    boolean isValid(String s) {
        if (s == null || s.isEmpty()) {
            return false;
        }
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } else if (c == ')' && !stack.isEmpty() && stack.peek() == '(') {
                stack.pop();
            } else if (c == ']' && !stack.isEmpty() && stack.peek() == '[') {
                stack.pop();
            } else if (c == '}' && !stack.isEmpty() && stack.peek() == '{') {
                stack.pop();
            } else {
                return false;
            }
        }
        // return true if no open parentheses left in stack
        return stack.isEmpty();
    }
}
