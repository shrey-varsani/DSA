package com.shrey.dsa.dp;

import java.util.Arrays;
import java.util.Scanner;

public class Methods {
   static int fibonacciMem(int n, int[] dp) {      // memoization approach -> Based on recursion
       if(n <= 1) return n;

       if(dp[n] != -1) return dp[n];

       return fibonacciMem(n - 1, dp) + fibonacciMem(n - 2, dp);

       /*
       TC => O(N)
       SC => O(N) + O(N) => O(N)  recursion call stack and array of N + 1 elements
      */
   } 

   static int fibonacciTab(int n, int[] dp) {
      // dp[0] = 0; dp[1] = 1;
      // for(int i=2; i<n; i++) {
      //    dp[i] = dp[i-1] + dp[i-2];
      // }

      // return dp[n];

      /*
       TC => O(N)
       SC => O(N)    no recursion call stack just array

       Remove space complexity => Use Two Pointers prev and prev2
      */
      int prev2 = 0, prev = 1;
      for(int i=2; i<=n; i++) {
         int curri = prev + prev2;
         prev2 = prev;     // put b into a first
         prev = curri;     // then put c into b (update b)
      }

      return prev;

      /*
       TC => O(N)
       SC => O(1)    no recursion call stack, no array, 
                     Just two pointers for prev values calculation
      */
   }





   public static void main(String[] args) {
      System.out.print("Enter the value of n: ");
      Scanner input = new Scanner(System.in);
      int n = input.nextInt();
      int[] dp = new int[n + 1];
      Arrays.fill(dp, -1);
      System.out.println(n + " th term of fibonacci series : " + fibonacciTab(n, dp));

      input.close();
   }
}
