package com.dmslob.learn;

import org.testng.annotations.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

/**
 * 1672. Richest Customer Wealth
 * You are given an m x n integer grid accounts
 * where accounts[i][j] is the amount of money the i-th customer has in the j-th bank.
 * Return the wealth that the richest customer has.
 * A customer's wealth is the amount of money they have in all their bank accounts.
 * The richest customer is the customer that has the maximum wealth.
 */
public class MaxCustomerWealthTest {

    // time complexity O(n x m)
    // space complexity O(1)
    int findMaxWealth(int[][] accounts) {
        int maxWealth = 0;
        for (int[] account : accounts) {
            int currentCustomerWealth = 0;
            for (int bank : account) {
                currentCustomerWealth += bank;
            }
            maxWealth = Math.max(maxWealth, currentCustomerWealth);
        }
        return maxWealth;
    }

    @Test
    public void should_find_max_wealth() {
        // given
        int[][] accounts = new int[][]{
                {7, 1, 3},
                {2, 8, 7},
                {1, 9, 5}
        };
        int expectedMaxWealth = 17;
        // when
        var actualMaxWealth = findMaxWealth(accounts);
        // then
        assertThat(actualMaxWealth).isEqualTo(expectedMaxWealth);
    }
}
