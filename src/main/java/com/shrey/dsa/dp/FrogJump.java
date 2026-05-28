package com.shrey.dsa.dp;

public class FrogJump {
    public static int frogJump(int[] heights, int n) {
        if(n == 0) return 0;
        // all possibilities

        // 1s and 2s
        // find min

        // index form

        int onces = frogJump(heights, n-1) + Math.abs(heights[n] - heights[n-1]);
        int twices = Integer.MAX_VALUE;
        if(n >= 2) twices = frogJump(heights, n-2) + Math.abs(heights[n] - heights[n-2]);;

        return Math.min(onces, twices);
    }

    public static int frogJumpDP(int[] heights) {
        // given => 1 to n

        int len = heights.length;
        int[] dp = new int[len + 1];

        return calculate(heights, len-1, dp);
    }

    public static int calculate(int[] heights, int stair, int[] dp) {
        if(stair == 0) return 0;

        if(dp[stair] != 0) return dp[stair];        // to avoid recalculation
        int once = calculate(heights, stair - 1, dp) + Math.abs(heights[stair] - heights[stair - 1]);

        int twice = Integer.MAX_VALUE;
        if(stair >= 2) twice = calculate(heights, stair - 2, dp) + Math.abs(heights[stair] - heights[stair - 2]);

        return dp[stair]= Math.min(once, twice);
    }

    public static int frogJumpTabulation(int[] heights) {
        int n = heights.length;
        int[] dp = new int[n + 1];
        // bottom up
        /* 
        look at base case first  => n == 0 return 0
        // dp[0] = 0

        then do it for i = 1 to n-1
        */ 
        return calculateTab(n-1, heights, dp);
    }

    public static int calculateTab(int stair, int[] heights, int[] dp) {
        // base case    
        dp[0] = 0;

        for(int i=1; i<=stair; i++) {
            int once = dp[i-1] + Math.abs(heights[i] - heights[i-1]);

            int twice = Integer.MAX_VALUE;
            if(i >= 2) { twice = dp[i-2] + Math.abs(heights[i] - heights[i-2]); }

            dp[i] = Math.min(once, twice);
        }

        return dp[stair];
    }

    // space optimization
    public static int calculateTabSpace(int stair, int[] heights) {
        // first => prev
        // second => prev2 

        int prev = 0;       // a
        int prev2 = 0;      // b
        for(int i=1; i<=stair; i++) {
            int once = prev + Math.abs(heights[i] - heights[i-1]);

            int twice = Integer.MAX_VALUE;
            if(i >= 2) twice = prev2 + Math.abs(heights[i] - heights[i-2]);

            int ans = Math.min(once, twice);

            // change the variables
            prev2 = prev;       // a = b
            prev = ans;        // b = c
        }

        return prev;           // n-1 (as prev2 will reach n at the end => That Will cause ArrayIndexOutOfBoundError)
    }

    public static void main(String[] args) {
        int[] heights = {2, 1, 3, 5, 4};

        System.out.println(frogJumpTabulation(heights));
    }
}
