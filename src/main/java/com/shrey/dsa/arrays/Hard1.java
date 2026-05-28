package com.shrey.dsa.arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Hard1 {

    static List<List<Integer>> fourSumOptimal(int[] arr, int target) {

        Set<List<Integer>> res = new HashSet<>();

        int len = arr.length;
        Arrays.sort(arr);

        for(int i=0; i<len; i++) {

            if(i > 0 && arr[i] == arr[i-1]) continue;

            for(int j=i+1; j<len; j++) {
                if(j != i && arr[j] == arr[j-1]) continue;

                int k = j + 1;
                int l = len - 1;

                while(k < l) {
                    int sum = arr[i] + arr[j];
                    sum += arr[k];
                    sum += arr[l];

                    if(sum == target) {
                        List<Integer> list = Arrays.asList(arr[i], arr[j], arr[k], arr[l]);
                        res.add(list);

                        k++;
                        l--;

                        while(k < l && arr[k] == arr[k-1]) k++;
                        while(k < l && arr[l] == arr[l+1]) l--;
                    } else if(sum < target) {
                        k++;
                    } else {
                        l--;
                    }
                }
            }
        }

        return new ArrayList<>(res);
    }

    static List<List<Integer>> fourSum2(int[] arr, int target) {        // O(n ^ 3)
        int len = arr.length;

        Set<List<Integer>> res = new HashSet<>();

        for(int i=0; i<len; i++) {
            for(int j=i+1; j<len; j++) {
                Set<Integer> set = new HashSet<>();
                // k and l
                for(int k=j+1; k<len; k++) {
                    int sum = arr[i] + arr[j];
                    sum += arr[k];

                    int last = target - sum;
                    if(set.contains(last)) {
                        List<Integer> list = Arrays.asList(arr[i], arr[j], arr[k], last);
                        Collections.sort(list);
                        res.add(list);
                    }

                    set.add(arr[k]);
                }
            }
        }

        return new ArrayList<>(res);
    }

    static List<List<Integer>> fourSum(int[] arr, int target) {     // O(n ^ 4)
        int len = arr.length;
        Set<List<Integer>> res = new HashSet<>();

        for(int i=0; i<len; i++) {
            for(int j=i+1; j<len; j++) {
                for(int k=j+1; k<len; k++) {
                    for(int l=k+1; l<len; l++) {
                        int sum = arr[i] + arr[j];
                        sum += arr[k];
                        sum += arr[l];

                        if(sum == target) {
                            List<Integer> list = Arrays.asList(arr[i], arr[j], arr[k], arr[l]);
                            Collections.sort(list);
                            res.add(list);
                        }
                    }
                }
            }
        }

        return new ArrayList<>(res);
    }

    static int[] twoSumOptimal(int[] arr, int target) {
        int len = arr.length;

        Map<Integer, Integer> map = new HashMap<>();

        for(int i=0; i<len; i++) {
            int remain = target - arr[i];

            if(map.containsKey(remain)) {           // remain => key && value => index
                return new int[] {map.get(remain), i};
            }

            map.put(arr[i], i);
        }

        return new int[] {-1};
    }

    static int[] twoSum2(int[] arr, int target) {
        int len = arr.length;

        int i=0, j=len-1;

        while(i < j) {
            int sum = arr[i] + arr[j];

            if(sum == target) {
                return new int[] {i, j};
            } else if(sum < target) {
                i++;
            } else {
                j--;
            }
        }

        return new int[] {-1};
    }

    static int[] twoSum(int[] arr, int target) {
        int len = arr.length;

        for(int i=0; i<len; i++) {
            for(int j=i+1; j<len; j++) {
                int sum = arr[i] + arr[j];
                if(sum == target) {
                    return new int[] {i, j};
                }
            }
        }

        return new int[] {-1};
    }

    static List<List<Integer>> ThreeSumOptimal(int[] arr) {
        int len = arr.length;
        List<List<Integer>> res = new ArrayList<>();

        Arrays.sort(arr);

        for(int i=0; i<len; i++) {

            if(i > 0 && arr[i] == arr[i-1]) {
                continue;
            }

            int j=i+1;
            int k=len-1;

            while(j < k) {
                int sum = arr[i] + arr[j] + arr[k];
                

                // three conditions
                if(sum < 0) {
                    j++;
                } else if(sum > 0) {
                    k--;
                } else {
                    // sum == 0
                    List<Integer> triplet = Arrays.asList(arr[i], arr[j], arr[k]);
                    res.add(triplet);

                    j++;
                    k--;

                    while(j < k && arr[j] == arr[j-1]) j++;
                    while(j < k && arr[k] == arr[k-1]) k--;
                }
            }
        }

        return res;
    }

    static List<List<Integer>> ThreeSum2(int[] arr) {
        int len = arr.length;
        Set<List<Integer>> res = new HashSet<>();

        for(int i=0; i<len; i++) {
            Set<Integer> set = new HashSet<>();

            for(int j=i+1; j<len; j++) {
                int target = -arr[i] - arr[j];

                if(set.contains(target)) {
                    List<Integer> list = Arrays.asList(arr[i], arr[j], target);
                    Collections.sort(list);
                    res.add(list);
                }

                set.add(arr[j]);
            }
        }

        return new ArrayList<>(res);
    }

    static List<List<Integer>> ThreeSum(int[] arr) {        // sum should be 0
        int len = arr.length;
        List<List<Integer>> res = new ArrayList<>();

        for(int i=0; i<len; i++) {
            for(int j=i+1; j<len; j++) {
                for(int k=j+1; k<len; k++) {
                    if(arr[i] + arr[j] + arr[k] == 0) {
                        List<Integer> list = Arrays.asList(arr[i], arr[j], arr[k]);
                        Collections.sort(list);
                        res.add(list);
                    }
                }
            }
        }

        return res;
    }
    public static void main(String[] args) {
        // int[] arr = {-1,0,1,2,-1,-4};

        // List<List<Integer>> ans = ThreeSumOptimal(arr);
        // for(List<Integer> list : ans) {
        //     for(int ele: list) {
        //         System.out.print(ele + " ");
        //     }

        //     System.out.println();
        // }
        int[] arr = {1,0,-1,0,-2,2};
        int target = 0;

        List<List<Integer>> res = fourSum(arr, target);
        for(List<Integer> list: res) {
            for(int i: list) {
                System.out.print(i + " ");
            }

            System.out.println();
        }
        System.out.println();

        List<List<Integer>> ans = fourSum2(arr, target);
        for(List<Integer> list: ans) {
            for(int i: list) {
                System.out.print(i + " ");
            }

            System.out.println();
        }

        System.out.println();

        List<List<Integer>> finalRes = fourSumOptimal(arr, target);
        for(List<Integer> list: finalRes) {
            for(int i: list) {
                System.out.print(i + " ");
            }

            System.out.println();
        }
        
    }

    static void printArr(int[] arr) {
        for(int i: arr) {
            System.out.print(i + " ");
        }

        System.out.println();
    }
}