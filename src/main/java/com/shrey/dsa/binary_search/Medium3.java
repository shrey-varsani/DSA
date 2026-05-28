package com.shrey.dsa.binary_search;

import java.util.Arrays;

public class Medium3 {

    static int counterPainters(int[] arr, int time) {
        // no of painters needed in the given time

        int currPainters = 1;
        int boards = 0;
        for(int i=0; i<arr.length; i++) {       // arr[i] => time at ith idx
            if(arr[i] + boards <= time) {
                boards += arr[i];
            } else {
                currPainters++;
                boards = arr[i];
            }
        }

        return currPainters;
    }  

    static int paintersPartition(int[] boards, int painters) {
        int len = boards.length;

        int start = getMinAndMax(boards)[0];
        int end = getSum(boards);

        while(start <= end) {
            int mid = start + ( end - start ) / 2;

            // mid => time 
            if(counterPainters(boards, mid) > painters) {

                // if needed painters exceeds than given no of painters 
                // reduce the no of painters needed => give more time to each painter
                // go forward to give more time 
                start = mid + 1;
            } else {
                // we got answer but to find the min => go to the left
                end = mid - 1;
            }
        }

        return start;
    }

    static int paintersPartitionBrute(int[] arr, int k) {
        int len = arr.length;

        // split array in k subarrays 
        // find out the max sum of each of subarray
        // find out the min of that set of max values 
        int min = getMinAndMax(arr)[0]; // one completes => waits for other to complete whole array
        int max = getSum(arr);          // only one painter => whole arr sum
        
        for(int i=min; i<=max; i++) {
            // count paiters 
            // <k => return i;
            if(counterPainters(arr, i) <= k) {
                return i;
            }
        }

        return min;       // 1 painter is enough   
    }

    static boolean isValidDis(int[] arr, int cows, int dist) {
        int currCows = 1;
        int lastCow = arr[0];       // starting distance in starting
        for(int i=0; i<arr.length; i++) {
            if(arr[i] - lastCow >= dist) {
                currCows++;
                lastCow = arr[i];
            } 

            if(currCows == cows) return true;
        }

        return false;       // must be currCows < cows
    }

    static int aggressiveCows(int[] arr, int cows) {        // arr => stalls
        int len = arr.length;

        // min distance will be 1 and max will be last idx value - 0th idx value
        // range => (1, last - first)
        
        Arrays.sort(arr);
        int start = 1, end = arr[len - 1] - arr[0];
        while(start <= end) {
            int mid = start + ( end - start ) / 2;

            if(isValidDis(arr, cows, mid) == true) {
                // go for max poss ans
                start = mid + 1;
            } else {
                // not valid dist => decrease dist
                end = mid - 1;
            }
        }

        return start;
    }

    static int getKthElementOfSortedArrBrute(int[] A, int[] B, int k) {
        int l1 = A.length; 
        int l2 = B.length;
        int[] C = new int[l1 + l2];
        int idx = 0;

        int i=0, j=0;
        while(i < l1 && j < l2) {
            C[idx] = (A[i] < B[j]) ? A[i++] : B[j++];
            idx++;
        }

        while(i < l1) C[idx++] = A[i++];
        while(j < l2) C[idx++] = B[j++];

        return C[k - 1];
    }

    static int getKthElementOfSortedArrBetter(int[] A, int[] B, int k) {
        int i=0, j=0;
        int count = 0;

        while(i < A.length && j < B.length) {
            int ans = -1;
            if(A[i] < B[j]) {
                ans = A[i];
            } else {
                ans = B[j];
            }

            count++;
            if(count == k) return ans;
        }

        while(i < A.length) {
            count++;
            if(count == k) return A[i];
            i++;
        }
        while(j < B.length) {
            count++;
            if(count == k) return B[j];
            j++;
        }

        return -1;
    }
    public static void main(String[] args) {
        int[] arr = {0,3,4,7,10,9};
        int cows = 4;
        //System.out.println(aggressiveCows(arr, cows));

        int[] boards = {5, 5, 5, 5};
        int k = 2;
        System.out.println(paintersPartition(boards, k));

        int[] A = {1, 3, 5, 7};
        int[] B = {2, 4, 6, 8, 9};
    }

    static int[] getMinAndMax(int[] arr) {
        int[] res = new int[2];

        int len = arr.length;
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        int i=0;
        if(len % 2 == 0) {
            if(arr[0] < arr[1]) {
                min = arr[0];
                max = arr[1];
            } else {
                min = arr[1];
                max = arr[0];
            }

            i = 2;
        } else {
            min = arr[0];
            max = arr[0];
            i=1;
        }

        while(i < len) {

            if(arr[i] > arr[i+1]) {
                if(arr[i] > max) max = arr[i];
                if(arr[i+1] < min) min = arr[i+1];
            } else {
                if(arr[i+1] > max) max = arr[i+1];
                if(arr[i] < min) min = arr[i];
            }
            i+=2;

            res[0] = min;
            res[1] = max;
        }

        return res;
    }

    static int getSum(int[] arr) {
        int sum = 0;
        for(int ele: arr) {
            sum += ele;
        }

        return sum;
    }
}
