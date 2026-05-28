package com.shrey.dsa.arrays;

import java.util.HashMap;
import java.util.Map;

public class Easy3 {

    static int getMissingElement(int[] arr) {
        int sum = 0;

        for(int ele: arr) {
            sum += ele;
        }

        int max = getMax(arr);
        int idealSum = max * (max + 1) / 2;
        return idealSum - sum;
    }

    static int missingElement(int[] arr, int n) {
        int sum = n * (n + 1) / 2;

        int currSum = 0;
        for(int i=0; i<arr.length; i++) {
            currSum += arr[i];
        }

        return sum - currSum;
    }

    static int getMissingElementHashing(int[] arr, int n) {
        int[] hash = new int[n+1];

        for(int i=0; i<arr.length; i++) {
            hash[arr[i]] = 1;
        }

        for(int i=1; i<n; i++) {
            if(hash[i] == 0) {
                return hash[i];
            }
        }

        return -1;      // no missing element
    }

    static int onlyOneSingleElement(int[] arr) {
        int max = getMax(arr);

        int[] freq = new int[max + 1];

        for(int i=0; i<arr.length; i++) {
            freq[arr[i]]++;
        }

        for(int i=0; i<freq.length; i++) {
            if(freq[i] == 1) {
                return i;
            }
        }

        return -1;      // all elements are repeating
    }

    static int onlyOneSingleElementMap(int[] arr) {
        Map<Integer, Integer> map = new HashMap<>();

        for(int i: arr) {
            map.put(i, map.getOrDefault(i, 0) + 1);
        }

        for(int i: arr) {
            if(map.get(i) == 1) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {1, 1, 2, 3, 3};
        System.out.println(onlyOneSingleElementMap(arr));
    }

    static int getMax(int[] arr) {
        int max = Integer.MIN_VALUE;

        for(int ele: arr) {
            if(ele > max) {
                max = ele;
            }
        }

        return max;
    }
}
