package com.shrey.dsa.dp;

public class FrogJumpK {
    public static int frogJumpUptoK(int[] heights, int k) {
        
        int n = heights.length;
        int[] dp = new int[n + 1];
        dp[0] = 0;
    
        // memoization

        // upto 2 
        // 2 vars 
        // upto k => k vars => better to use loop
        return calculateTab(n-1, heights, dp, k);       // O(n * k)
    }

    public static int calculateTab(int stairs, int[] heights, int[] dp, int k) {
        if(stairs == 0) return 0;
        dp[0] = 0;
        if(dp[stairs] != 0) return dp[stairs];

        int minSteps = Integer.MAX_VALUE;

        for(int i=1; i<stairs; i++) {
            // upto k => for loop 

            for(int j=1; j<=k; j++) {
                // 1, 2, 3 upto k
                if(i - j >= 0) {
                    int jumps = dp[i - j] + Math.abs(heights[i] - heights[i-j]);

                    minSteps = Math.min(minSteps, jumps);
                }
            }
        }

        return dp[stairs] = minSteps;
    }

    public static int calculateMemo(int stairs, int[] heights, int k) {
        // not storing the results => Will lead to TLE
        if(stairs == 0) return 0;

        int minSteps = Integer.MAX_VALUE;
        // recursion
        for(int i=1; i<=k; i++) {
            if(stairs - i >= 0) {   // stairs - 1, stairs - 2, stairs - 3,...
                int jump = calculateMemo(stairs - i, heights, k) + 
                Math.abs(heights[stairs] - heights[stairs - i]);

                minSteps = Math.min(minSteps, jump);
            }
        }

        return minSteps;
    }

    public static int calculateMemoFixed(
        int stairs,
        int[] heights, int[] dp,        // O(n) 
        int k
    ) {
        if(stairs == 0) return 0;

        if(dp[stairs] != 0) return dp[stairs];

        int minSteps = Integer.MAX_VALUE;

        //recursion upto k
        for(int i=1; i<=k; i++) {       // O(k)
            // recursion
            if(stairs - i >= 0) {
                int jump = calculateMemoFixed(stairs - i, heights, dp, k) + 
                            Math.abs(heights[stairs] - heights[stairs - i]);
                
                minSteps = Math.min(minSteps, jump);
            }
            
            dp[i] = minSteps;       // regular update => store in the table/ array
        }

        dp[stairs] = minSteps;
        return dp[stairs];

        /* 
        Space Complexity => upto O(k) from O(n) if given k < n
        */
    }
}
