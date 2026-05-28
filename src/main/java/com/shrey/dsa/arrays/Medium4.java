package com.shrey.dsa.arrays;

import java.util.HashMap;

public class Medium4 {

    static int countSumArrSumIsKOptimized(int[] arr, int sum) {
        int count = 0;
        int prefixSum = 0;

        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);

        for (int i : arr) {
            prefixSum += i;

            if (map.containsKey(prefixSum - sum)) {
                count += map.get(prefixSum - sum); // get the count
            }

            map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1);
        }

        return count;
    }

    static int countSumArrSumIsKBetter(int[] arr, int sum) {
        int len = arr.length;
        int count = 0;

        for (int i = 0; i < len; i++) {
            int currSum = 0;
            for (int j = i; j < len; j++) {
                currSum += arr[j];

                if (currSum == sum) {
                    count++;
                }
            }
        }

        return count;
    }

    static int countSumArrSumIsK(int[] arr, int sum) {
        int len = arr.length;
        int count = 0;

        for (int i = 0; i < len; i++) {
            for (int j = i; j < len; j++) {
                int currSum = 0;
                for (int k = i; k <= j; k++) {
                    currSum += arr[k];
                }

                if (currSum == sum) {
                    count++;
                }
            }
        }

        return count;
    }

    public static void main(String[] args) {
        int[] arr = { 1, 0, 1, 0, 1 };
        int k = 1;

        System.out.println(countSumArrSumIsKOptimized(arr, k));
    }
}
