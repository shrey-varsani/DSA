package com.shrey.dsa.arrays;

import java.util.HashMap;
import java.util.Map;

public class Easy4 {

    static int maxLenSumArrWithSumOptimized(int[] arr, int sum) {
        int len = arr.length;

        int maxLen = 0, currSum = arr[0];
        int start = 0, end = 0;

        while(end < len) {

            while(start <= end && currSum > sum) {
                currSum -= arr[start];
                start++;
            }

            if(currSum == sum) {
                int endIdx = end;
                int startIdx = start;


                maxLen = Math.max(maxLen, end - start + 1);
            }
            end++;
            if(end < len) currSum += arr[end];
        }

        return maxLen;
    }

    static int maxLenSumArrWithSumBetter(int[] arr, int sum) {
        int len = arr.length;

        int max = 0, currSum = 0;
        Map<Integer, Integer> map = new HashMap<>();

        for(int i=0; i<len; i++) {
            currSum += arr[i];

            if(currSum == sum) {
                max = Math.max(max, i + 1);
            }

            int rem = currSum - sum;
            if(map.containsKey(rem)) {
                int currLen = i - (map.get(rem));
                max = Math.max(max, currLen);
            }

            if(!map.containsKey(currSum)) {
                map.put(currSum, i);
            }
        }

        return max;
    }

    static int maxLenSumArrWithSumKN2(int[] arr, int sum) {
        int len = arr.length;
        int maxLen = 0, count = 0;

        for(int i=0; i<len; i++) {

            int currSum = 0;
            for(int j=i; j<len; j++) {
                currSum += arr[j];

                if(currSum == sum) {
                    maxLen = Math.max(maxLen, j - i + 1);
                    count++;
                }
            }
        }

        return maxLen;
    }

    static int maxLenSumArrWithSumKBrute(int[] arr, int sum) {
        // k => given sum

        int len = arr.length;
        int max = 0, count = 0;

        for(int i=0; i<len; i++) {
            for(int j=i; j<len; j++) {
                int currSum = 0;

                for(int k=i; k<=j; k++) {
                    currSum += arr[k];
                }

                // after the sum check for the current subarray currSum and length;
                if(sum == currSum) {
                    max = Math.max(max, j - i + 1);
                    count++;
                } 
            }
        }

        return max;
    }
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 1, 1, 1, 1, 4, 2, 3};
        System.out.println(maxLenSumArrWithSumOptimized(arr, 3));
    }
}
