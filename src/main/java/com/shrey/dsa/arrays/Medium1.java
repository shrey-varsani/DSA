package com.shrey.dsa.arrays;

import java.util.ArrayList;
import java.util.List;

public class Medium1 {

    static List<List<Integer>> getPascalTrinagle(int rows) {
        List<List<Integer>> ans = new ArrayList<>();

        // print the result
        for (int i = 1; i <= rows; i++) {
            List<Integer> curr = getRow(i);
            ans.add(curr);
        }

        return ans;
    }

    static List<Integer> getRow(int rows) {
        List<Integer> res = new ArrayList<>();

        res.add(1);

        int ans = 1;
        for (int i = 1; i < rows; i++) {
            ans *= (rows - i);
            ans /= i;

            res.add(ans);
        }

        return res;
    }

    public static void main(String[] args) {
        int rows = 5;
        System.out.println("Pascal Triangle: ");

        List<List<Integer>> result = getPascalTrinagle(5);

        for (List<Integer> res : result) {
            for (int i : res) {
                System.out.print(i + " ");
            }

            System.out.println();
        }

    }
}
