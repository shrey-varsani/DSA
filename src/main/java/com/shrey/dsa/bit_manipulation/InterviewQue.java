package com.shrey.dsa.bit_manipulation;

import java.util.ArrayList;
import java.util.List;

public class InterviewQue {

    static int minBitsFlip(int n, int m) {
        // count no of min bits to convert n into m

        // xor => different bits
        int mask = n ^ m;
        // count bits
        int count = 0;
        while(mask != 0) {
            mask = (mask & mask-1);
            count++;
        }

        return count;

    }

    static int singleNumber(int[] arr) {
        int res = 0;
        for(int num: arr) {
            res ^= num;
        }

        return res;
    }
    static int xorFromLtoRBrute(int l, int r) {
        int res = 0;
        for(int i=l; i<=r; i++) {
            res ^= i;
        }

        return res;
    }

    static List<List<Integer>> powerSet(int[] arr) {
        int n = arr.length;
        int subsets = 1 << n;

        List<List<Integer>> res = new ArrayList<>();

        for(int i=0; i<subsets; i++) {
            List<Integer> list = new ArrayList<>();
            for(int j=0; j<n; j++) {
                if(((1 << j) & i) != 0) {
                    list.add(arr[j]);
                }
            }

            res.add(list);
        }

        return res;
    }

    static int xorFromLtoRBetter(int l, int r) {
        return xorTill(l - 1) ^ xorTill(r);
       // 1 to l-1 and l to r 
       // 1 to l-1 is cancelled by xor between [1, l-1] and [l, r] 
    }
    static int xorTill(int n) {
        // pattern 
         
        if(n % 4 == 1) return 1;
        else if(n % 4 == 2) return n+1;
        else if(n % 4 == 3) return 0;
        
        return n;
    }

    static int[] singleNumbers(int[] arr) {
        // two buckets

        int res = 0;    // xor operation on ar
        for(int num: arr) res ^= num;

        // find the right most set bit of the result 
        int rightMost = (res & (res-1)) ^ res;

        // take two buckets and store one number that has same rightmost setbit
        // as rightMost variable has and store others in second bucket

        // repeating numbers will be cancelled due to xor in same bucket
        // at the end w'll get two diff buckets containing one numbers

        int b1 = 0, b2 = 0;
        for(int num: arr) {
            // check for right most set bit

            /*
             * we want to check for the right most bit that if it is in the same
             * index (place) or not of the rightMost variable
             * 
             * so just take the reference of rightMost variable and do AND operation
             * if they both are same then it will be 0 => we have found one number
             * which is appearing only once
             * put in b1 bucket
             */
            if((num & rightMost) == 1) {
                b1 ^= num;
            } else {
                b2 ^= num;
            }
        }

        return new int[]{b1, b2};
    }
    public static void main(String[] args) {
        int l = 3, r = 5;
        //System.out.println(xorFromLtoRBetter(l, r));

        System.out.println(singleNumbers(new int[]{1, 2, 1, 2, 3, 4})[0]);
    }
}
