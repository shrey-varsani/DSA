package com.shrey.dsa.dp;

public class Stairs {
    // recursion => Try all possible ways(count all ways) and possibly the best way


    static int stairsTillN(int n) {         // TLE  will occured
        // find the possible no of ways to reach nth stair
        // from 0 

        if(n == 0) {
            return 0;       // reaching 0 to 0 there is no way => return 0
        }

        if(n == 1) return 1;        // from 1 to 0 => Only 1 way => return 1

        int ones = stairsTillN(n - 1);
        int twice = stairsTillN(n - 2);
        return ones + twice;
    }

    static int stairsTillNOpt(int n) {
        if(n <= 2) return n;

        int[] dp = new int[n + 1];
        dp[1] = 1; dp[2] = 2;
        for(int i=3; i<=n; i++) {
            dp[i] = dp[i-1] + dp[i-2];
        }

        return dp[n];
    }

    public static void main(String[] args) {
        int n = 9;
        System.out.println(stairsTillN(n));
    }
}
