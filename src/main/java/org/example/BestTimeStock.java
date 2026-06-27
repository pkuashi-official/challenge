package org.example;

public class BestTimeStock {
    public int maxProfit(int[] prices) {
        if (prices == null || prices.length < 2) return 0;

        int i = 0, j = 1;
        int min = prices[0], max = 0;
        int min_index = 0;
        for (; j < prices.length; j++) {
            if (prices[j] < min) {
                min = prices[j];
                min_index = j;
            }

            if (prices[j] - min > max) {
                max = prices[j] - min;
                i = min_index;
            }
        }
        return max;
    }
}

