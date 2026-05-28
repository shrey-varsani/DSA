package com.shrey.dsa.recursion;

public class GenerateAllSubstrings {
    public static void generate(char[] arr, int idx) {
        if(idx == arr.length) {
            System.out.println(new String(arr));
            return;
        }
        // put 0
        arr[idx] = '0';
        generate(arr, idx + 1);

        // put 1
        arr[idx] = '1';
        generate(arr, idx + 1);
    }

    public static void main(String[] args) {
        generate(new char[3],0);
    }
}
