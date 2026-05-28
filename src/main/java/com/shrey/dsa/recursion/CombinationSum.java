package com.shrey.dsa.recursion;

import java.util.ArrayList;
import java.util.List;

public class CombinationSum {

    /*
    TC => O(2 ^ T)
    T => target 
    

    IN worst case => T is 1 so we have to do recursion for T - 1 => means T times

    OR 


    TC => O((2 ^ n) * k)
    n => length of array

    every position we have two options => select or don't select

    k => no of times we call the function to create a solution 
    means k => length of one combination
     */
    public static void findSols(int[] arr, int idx, int target, List<Integer> curr, List<List<Integer>> res) {
        if(idx == arr.length) {
            // can' find more => find target == 0 ?
            if(target == 0) {
                res.add(new ArrayList<>(curr));
                return;
            }
            return;
        }
        // if element is larger than target required => don't pick => go for the next index call
        // select
        if(arr[idx] <= target) {        // poss. that after removing element from the list after return from the last call => the next choice is larger than the required target 
            curr.add(arr[idx]);
            // call for the target - arr[idx]
            /*
            same element is allowed => stay at the same index
            */
            findSols(arr, idx, target - arr[idx], curr, res);

            // return => remove the last element from the list then do => no select
            curr.remove(curr.size() - 1);
        }

      findSols(arr, idx + 1, target, curr, res);
    }

    public static List<List<Integer>> comboSum(int[] arr, int target) {
        List<List<Integer>> res = new ArrayList<>();
        findSols(arr, 0, target, new ArrayList<>(), res);
        return res;
    }

    public static void main(String[] args) {
        int[] arr = {2, 3, 6, 7};
        List<List<Integer>> res = comboSum(arr, 8);
        System.out.println(res);
    }
}
