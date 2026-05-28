package com.shrey.dsa.contests;

import java.util.*;

public class EightFebContest {
    public int countDominantIndices(int[] arr) {
        int cnt = 0;
        int len = arr.length;

        for(int i=0; i<len; i++) {
            int sum = remainSum(arr, i);
            double avg = (sum / (len - i - 1));

            if(arr[i] > avg) cnt++;
        }

        return cnt;
    }

    public int remainSum(int[] arr, int i) {
        int sum = 0;
        for(int idx=i+1; idx<arr.length; idx++) {
            sum += arr[idx];
        }

        return sum;
    }

    public List<Long> mergeAdjacent(int[] nums) { 
        List<Long> res = new ArrayList<>();
        int len = nums.length;

        int i = 0;
        while(i < len) {
            long sum = nums[i];
            int j = i + 1;
            while(j < len && nums[j] == nums[i]) {
                sum += nums[j];
                i++;
            }

            res.add(sum);
            i++;
        }

        return res;
    }

    public List<Long> mergeAdjacentStack(int[] nums) { 
        List<Long> res = new ArrayList<>();
        int len = nums.length;

        for(int num: nums) {
            if(!res.isEmpty() && res.get(res.size() - 1) == num) {
                res.add(res.remove(res.size() - 1) + num);
            } else { res.add((long)num); }
        }
        return res;
    }

    public List<Long> mergeAdjacent3(int[] nums) { 
        List<Long> res = new ArrayList<>();
        int len = nums.length;

        int i = 0;
        while(i < len) {
            long sum = nums[i];
            int j = i + 1;
            while(j < len && nums[j] == nums[i]) {
                sum += nums[j];
                i++;
            }

            res.add(sum);
            i = j;
        }

        return res;
    }

    public List<Long> mergeAdjacent4(int[] nums) { 
        List<Long> res = new ArrayList<>();
        int len = nums.length;

        long curr = nums[0];

        for(int i=1; i<len; i++) {
            int j = i - 1;
            if(nums[i] == nums[j]) {
                curr += nums[i];
            } else {
                res.add(curr);
                curr = nums[i];
            }
        }

        res.add(curr);
        return res;
    }
}
