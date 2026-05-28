package com.shrey.dsa.recursion;

import java.util.*;

public class CombinationSum2 {
    public List<List<Integer>> comboSum2(int[] arr, int target) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(arr);
        generateCombos(arr, target, 0, new ArrayList<>(), res);
        return res;
    }

    public void generateCombos(int[] arr, int target, int idx, List<Integer> curr, List<List<Integer>> res) {
        if(target == 0) {
            res.add(new ArrayList<>(curr));
            return;
        }

        for(int i=idx; i<arr.length; i++) {
            if(i > idx && arr[i] == arr[i-1]) continue;
            if(arr[i] > target) break;

            curr.add(arr[i]);
            generateCombos(arr, target - arr[i], i + 1, curr, res);
            curr.remove(curr.size() - 1);
        }
    }
}
