package com.shrey.dsa.arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Medium2 {

    // {100, 102, 100, 101, 101, 4, 3, 2, 2, 1, 1, 1, 2};

    static int longestConsecutiveSequenceOptimized(int[] arr) {

        Set<Integer> set = new HashSet<>();

        for (int i : arr) {
            set.add(i);
        }

        int longest = 0;

        for (int num : arr) {
            if (!set.contains(num - 1)) { // first element of arr in set
                int count = 1;
                int curr = num;

                while (set.contains(curr + 1)) { // search for the next bigger element
                    curr += 1;
                    count++;
                }

                longest = Math.max(longest, count);
            }
        }

        return longest;
    }

    static int longestConsecutiveSequence(int[] arr) {
        int len = arr.length;

        if (len == 0) {
            return 0;
        }

        Arrays.sort(arr);
        int longest = 1, count = 0;
        int lastSmallest = Integer.MIN_VALUE;

        for (int i = 0; i < len; i++) {
            if (lastSmallest == arr[i]) {
                continue;
            }

            else if (lastSmallest == arr[i] - 1) {
                count++;
            } else {
                count = 1;
            }

            lastSmallest = arr[i];
            longest = Math.max(count, longest);
        }

        return longest;
    }

    static int longestConsecutiveSequenceBrute(int[] arr) {
        int len = arr.length;

        int longest = 1;

        for (int i = 0; i < len; i++) {
            int curr = arr[i];
            int count = 1;

            while (search(arr, curr + 1) == true) {
                count++;
                curr = curr + 1;
            }

            longest = Math.max(count, longest);
        }

        return longest;
    }

    static boolean search(int[] arr, int target) {
        for (int i : arr) {
            if (i == target) {
                return true;
            }
        }

        return false;
    }

    static List<Integer> leadersInArrOptimized(int[] arr) {
        List<Integer> list = new ArrayList<>();
        // reverse iteration

        int len = arr.length;
        int max = arr[len - 1];
        list.add(max);

        for (int i = len - 2; i >= 0; i--) {
            if (arr[i] > max) {
                list.add(arr[i]);
                max = Math.max(max, arr[i]);
            }
        }

        return list;
    }

    static List<Integer> leadersInArr(int[] arr) {
        List<Integer> list = new ArrayList<>();
        int len = arr.length;

        for (int i = 0; i < len; i++) {
            boolean leader = true;

            for (int j = i + 1; j < len; j++) {
                if (arr[j] > arr[i]) {
                    leader = false;
                    break;
                }
            }

            if (leader == true) {
                list.add(arr[i]);
            }
        }

        return list;
    }

    public static void main(String[] args) {
        int[] arr = { 100, 102, 100, 101, 101, 4, 3, 2, 2, 1, 1, 1, 2 };
        System.out.println(longestConsecutiveSequenceOptimized(arr));

        // List<Integer> res = leadersInArrOptimized(arr);
        // System.out.println(res);
    }
}
