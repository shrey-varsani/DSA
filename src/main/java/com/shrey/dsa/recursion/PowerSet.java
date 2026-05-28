package com.shrey.dsa.recursion;

import java.util.ArrayList;
import java.util.List;

public class PowerSet {
    // print all possible subsequences of a string

    // abc => a, b, c, ab, ac, bc, abc

    public static void powerSet(int idx, int[] nums, List<Integer> curr, List<List<Integer>> res) {
        if(idx == nums.length) {
            res.add(new ArrayList<>(curr));
            return;
        }

        // // add 
        // curr.add(nums[idx]);
        // powerSet(idx + 1, nums, curr, res);

        // // remove the last element
        // curr.remove(curr.size() - 1);

        // // call again for the remain choice => exclude
        // powerSet(idx + 1, nums, curr, res);

        // exclude
        powerSet(idx + 1, nums, curr, res);
        
        // include
        curr.add(nums[idx]);

        // next call => remove
        powerSet(idx + 1, nums, curr, res);

        // remove
        curr.remove(curr.size() - 1);
    }

    static boolean flag = false;
    static boolean printSubseqWithSum(int idx, int[] nums, List<Integer> curr, int sum, int currSum) {
        if(idx == nums.length) {
                if(currSum == sum && flag == false) {
                    System.out.println(curr);
                    return true;
                }

            return false;
        }

        // include
        curr.add(nums[idx]);
        currSum += nums[idx];

        // next call
        if(printSubseqWithSum(idx + 1, nums, curr, sum, currSum)) return true;

        // remove last
        curr.remove(curr.size() - 1);
        currSum -= nums[idx];

        // next call => exclude
        if(printSubseqWithSum(idx + 1, nums, curr, sum, currSum)) return true;

        return false;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 1};
        // List<List<Integer>> res = new ArrayList<>();
        // powerSet(0, arr, new ArrayList<>(), res);

        // System.out.println(res);
        printSubseqWithSum(0, arr, new ArrayList<>(), 2, 0);
    }
}
