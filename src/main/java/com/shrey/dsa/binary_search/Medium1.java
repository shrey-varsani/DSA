package com.shrey.dsa.binary_search;

public class Medium1 {

    static int calcuateHours(int[] arr, int perHour) {
        int currHours = 0;
        for(int i=0; i<arr.length; i++) {
            currHours += Math.ceil((double) arr[i]/ (double) perHour);
        }

        return currHours;
    }

    static int kokoEatingBananas(int[] arr, int hours) {
        int start = 1, end = getMax(arr);
        while(start <= end) {
            int mid = start + ( end - start ) / 2;

            if(calcuateHours(arr, mid) <= hours) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }

        return start;
    }

    static int kokoEatingBananasBrute(int[] arr, int hours) {
        int len = arr.length;

        int max = getMax(arr);
        for(int i=1; i<=max; i++) {
            // check for every cap
            if(calcuateHours(arr, i) <= hours) {
                return i;
            }
        }

        return -1;
    }

    static int kthMissingPositive(int[] arr, int k) {
        int start = 0, end = arr.length - 1;
        while(start <= end ) {
            int mid = start + ( end - start ) / 2;

            // index should be index + 1
            // missing is confirm
            int missing = arr[mid] - (mid + 1);
            if(missing < k) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }

        return start + k;       // high + 1 + k;
    }

    static int kthMissingPositiveBrute(int[] arr, int k) {
        for(int i=0; i<arr.length; i++) {
            if(arr[i] <= k) {
                k++;
            } else break;
        }

        return k;
    }

    static int getSquareRoot(int n) {
        if(n < 0) return -1;        // can't find square root
        if(n == 0) return 0;

         int start = 1, end = n;
         int ans = -1;

         while(start <= end) {
            int mid = start + ( end - start ) / 2;

            int num = mid * mid;
            if(num == n) return mid;

            else if(num < n) {
                ans = mid;
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }

         return ans;
    }

    static int getNthRootBrute(int n, int m) {      // n = 3 and m = 27
        for(int i=1; i<=m; i++) {
            long res = getNum(i, n);
            if(res == (long)m) {
                return i;
            } else if(res > (long)m) break;
        }

        return -1;
    }

    static long getNum(int num, int power) {
        long ans = 1;
        long base = num;

        // power expo method
        while(power > 0) {
            if(power % 2 == 1) {
                power--;
                ans *= base;
            } else {
                power /= 2;
                base *= base;
            }
        }

        return ans;
    }
    public static void main(String[] args) {
        //int n = 0;
        //System.out.println(getSquareRoot(n));

        // int n = 3, m = 64;
        // System.out.println(getNthRootBrute(n, m));

        // int[] arr = {4, 7, 9, 10};
        // int k = 4;
        // System.out.println(kthMissingPositive(arr, k));

        int[] arr = {7, 15, 6, 3};
        int hours = 8;
        System.out.println(kokoEatingBananas(arr, hours));
    }

    static int getMax(int[] arr) {
        int max = Integer.MIN_VALUE;
        for(int i: arr) {
            max = Math.max(max, i);
        }

        return max;
    }
}