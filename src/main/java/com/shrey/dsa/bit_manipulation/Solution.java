package com.shrey.dsa.bit_manipulation;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Solution {

    private static final int N = 100000;

    private int[] spf = new int[N + 1];

    public Solution() {
        for (int i = 2; i <= N; i++) {
            spf[i] = i;
            sieve();
        }
    }

    public void sieve() {
        for (int i = 2; i * i <= N; i++) {
            if (spf[i] == i) {
                for (int j = i * i; j <= N; j += i) {
                    if (spf[j] == j)
                        spf[j] = i;
                }
            }
        }
    }

    private List<Integer> primeFactOfNumber(int n) {
        List<Integer> res = new ArrayList<>();
        while (n > 1) {
            res.add(spf[n]);
            n /= spf[n];
        }

        return res;
    }

    // public List<List<Integer>> primeFactors(int[] queries) {
    // List<List<Integer>> res = new ArrayList<>();

    // for(int num: queries) {
    // res.add(primeFactOfNumbers(num));
    // }

    // return res;
    // }

    public static void main(String[] args) {
        int[] queries = { 2, 3, 4, 5, 6 };
        Solution solution = new Solution();

        // List<List<Integer>> res = solution.primeFactors(queries);
        // for (List<Integer> sub : res) {
        //     for (int num : sub) {
        //         System.out.print(num + " ");
        //     }

        //     System.out.println();
        // }
    }
}
