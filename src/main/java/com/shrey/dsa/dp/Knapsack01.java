package com.shrey.dsa.dp;

public class Knapsack01 {

    static int knapsack(int items, int[] wt, int[] profit, int W) {
        // W => Weight Capacity

        int[][] dp = new int[items + 1][W + 1];
        for(int i=0; i<=items; i++) {
            for(int w=0; w<=W; w++) {
                if(i == 0 || w == 0) {
                    // no profit 
                    dp[i][w] = 0;
                } else if(wt[i] <= w) {
                    dp[i][w] = Math.max(
                        dp[i-1][w],
                        dp[i-1][w - wt[i]] + profit[i]
                    );
                } else {
                    dp[i][w] = dp[i-1][w];
                }
            }
        }

        return dp[items][W];
    }
    public static void main(String[] args) {
        int[] profit = {1, 2, 5, 6};
        int[] wt = {2, 3, 4, 5};

        System.out.println(knapsack(4, wt, profit, 8));
    }
}
