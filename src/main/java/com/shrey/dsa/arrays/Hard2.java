package com.shrey.dsa.arrays;

import java.util.*;

public class Hard2 {

    static int maxProductSubArrOpt(int[] arr) {
        // Prefix and Suffix
        int len = arr.length;
        
        int max = Integer.MIN_VALUE;

        int prefix = 1, suffix = 1;

        for(int i=0; i<len; i++) {
            if(prefix == 0) prefix = 1;
            if(suffix == 0) suffix = 1;

            prefix = prefix * arr[i];
            suffix = suffix * arr[len - i - 1];
            max = Math.max(max, Math.max(suffix, prefix));
        }

        return max;
    }

    static int maxProductSubArr2(int[] arr) {
        int len = arr.length;
        int max = Integer.MIN_VALUE;

        for(int i=0; i<len; i++) {

            int prod = 1;
            for(int j=i; j<len; j++) {
                prod *= arr[j];

                max = Math.max(max, prod);
            }
        }

        return max;
    }

    static int maxProductSubArr(int[] arr) {
        int len = arr.length;
        int max = Integer.MIN_VALUE;

        for(int i=0; i<len; i++) {
            for(int j=i; j<len; j++) {
                int prod = 1;

                for(int k=i; k<=j; k++) {
                    prod *= arr[k];
                }

                max = Math.max(prod, max);
            }
        }

        return max;
    }

    static int[][] mergeIntervalsOptimized(int[][] intervals) {
        int rows = intervals.length;

        List<int[]> res = new ArrayList<>();
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        for(int i=0; i<rows; i++) {
            if(res.isEmpty() || intervals[i][0] > res.get(res.size() - 1)[1]) {
                res.add(intervals[i]);
            } else {
                int[] currInterval = intervals[i];
                res.get(res.size() - 1)[1] = Math.max(res.get(res.size() - 1)[1], currInterval[1]);
            }
        }

        return res.toArray(new int[res.size()][]);
    }

    static int[][] mergeIntervals2(int[][] intervals) {
        int rows = intervals.length;

        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));
        List<int[]> res = new ArrayList<>();
        res.add(intervals[0]); // add first interval ( 0th index )

        for(int i=1; i<rows; i++) {
            int[] currInterval = intervals[i];
            int[] prevInterval = res.get(res.size() - 1);

            // for overlapping 
            if(currInterval[0] <= prevInterval[1]) {
                currInterval[1] = Math.max(currInterval[1], prevInterval[1]);
            } else {
                // no overlap, just add new interval
                res.add(currInterval);
            }
        }

        return res.toArray(new int[res.size()][]);
    }

    static int[][] mergeIntervalsBrute(int[][] intervals) {
        int rows = intervals.length;
        int cols = intervals[0].length;

        // res => list
        List<int[]> res = new ArrayList<>();

        // sort intervals arr
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        for(int i=0; i<rows; i++) {
            int low = intervals[i][0];
            int high = intervals[i][1];

            // if already exists and list is not empty => continue
            if(!res.isEmpty() && intervals[i][1] <= res.get(res.size() - 1)[1]) {
                continue;
            }

            // can overlap or new interval

            for(int j=i+1; j<rows; j++) {
                // overlapp
                if(intervals[j][0] <= high) {
                    high = Math.max(high, intervals[j][1]);
                } else {
                    break;      // will put new interval
                }
            }
            res.add(new int[] {low, high}); 
        }

        return res.toArray(new int[res.size()][]);
    }
    public static void main(String[] args) {
        // int[][] arr = {{1,3},{2,6},{8,10},{15,18}};
        // print2DArr(arr);
        // //System.out.println(arr.length);

        // int[][] res = mergeIntervalsOptimized(arr);
        // print2DArr(res);

        int[] arr = {1,2,-3,0,-4,-5};
        System.out.println(maxProductSubArr(arr));
        System.out.println(maxProductSubArr2(arr));
        System.out.println(maxProductSubArrOpt(arr));

    }

    static void printArr(int[] arr) {
        for(int i: arr) {
            System.out.print(i + " ");
        }

        System.out.println();
    }

    static void print2DArr(int[][] arr) {
        for(int row[]: arr) {
            for(int ele: row) {
                System.out.print(ele + " ");
            }

            System.out.println();
        }

        System.out.println();
    }
}
