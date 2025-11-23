package com.dmslob.easy;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

// You have prices of stock in each day int array [2, 1, 5, 6, 7, 3, 4].
// Each position represents a day.
// first day = prices[0] = 2, second day = prices[1] = 1 etc...
// your task is to find maximum profit value when you can buy stock and sell it with maximum profit.
// it should be borne in mind that you can only calculate the profit by selling in the days following the purchase
//
// Example:
// [2,1,5,6,7,3,4] response should be 6.
// Because you can buy with price 1 and sell with price 7.
public class MaximumProfitSolutionTest {

    int calculate(int[] prices) {
        int maxProfit = 0;
        int buy = 0;
        for (int sell = 1; sell < prices.length - 1; sell++) {
            if (prices[sell] > prices[buy]) {
                int profit = prices[sell] - prices[buy];
                maxProfit = Math.max(maxProfit, profit);
            } else {
                buy = sell;
            }
        }
        return maxProfit;
    }

    @DataProvider
    public static Object[][] prices_data() {
        return new Object[][]{
                {new int[]{2, 1, 5, 6, 7, 3, 4}, 6},
                {new int[]{7, 1, 5, 3, 6, 4}, 5},
                {new int[]{7, 6, 4, 3, 1}, 0}
        };
    }

    @Test(dataProvider = "prices_data")
    void should_find_max_profit(int[] prices, int expectedProfit) {
        // when
        int maxProfit = calculate(prices);
        // then
        assertThat(maxProfit).isEqualTo(expectedProfit);
    }
}
