package com.shrey.dsa.contests;

import java.util.*;

public class FifteenFebContest {
    public static List<Integer> sortBulbs(List<Integer> bulbs) {
        List<Integer> res = new ArrayList<>();
        Map<Integer, Integer> map = new HashMap<>();
        for(int bulb: bulbs) {
            map.put(bulb, map.getOrDefault(bulb, 0) + 1);
        }

        for(var num: map.entrySet()) {
            if(num.getValue() % 2 == 1) {
                res.add(num.getKey());
            }
        }

        Collections.sort(res);
        return res;
    }

    public static List<Integer> sortBulbs2(List<Integer> bulbs) {
        List<Integer> res = new ArrayList<>();

        boolean[] state = new boolean[101];
        for(int bulb: bulbs) {
            state[bulb] = !state[bulb];
        }

        for(int i=0; i<=100; i++) {
            if(state[i]) {
                res.add(i);
            }
        }

        return res;
    }

    static int uniqueFreq(int[] nums) {
        Map<Integer, Integer> freq = new HashMap<>();
        for(int i: nums) {
            freq.put(i, freq.getOrDefault(i, 0) + 1);
        }

        Map<Integer, Integer> resMap = new HashMap<>();
        for(int i: freq.values()) {
            resMap.put(i, resMap.getOrDefault(i, 0) + 1);
        }

        for(int num: nums) {
            if(resMap.get(freq.get(num)) == 1) return num;
        }

        return -1;
    }

    public boolean isAlmostPalindrome(String str) {
        int l = 0, r = str.length() - 1;

        while(l < r) {
            if(str.charAt(l) != str.charAt(r)) {
                // then only check for almost palindrome
                return isPalindrome(str, l + 1, r) || isPalindrome(str, l, r - 1);
            }
            l++;
            r--;
        }

        return true;
    }

    public boolean isPalindrome(String str, int l, int r) {
        while(l < r) {
            if(str.charAt(l) != str.charAt(r)) return false;

            l++;
            r--;
        }

        return true;
    }

    public int maxLenAlmostPalindrome(String str) {
        int maxLen = 0;
        for(int i=0; i<str.length(); i++) {
            // odd
            maxLen = Math.max(maxLen, allowenceFor1(str, i, i));

            // even
            maxLen = Math.max(maxLen, allowenceFor1(str, i, i + 1));
        }

        return maxLen;
    }

    public int allowenceFor1(String str, int l, int r) {
        int misMatch = 0;
        int len = 0;

        while(l < r) {
            if(str.charAt(l) != str.charAt(r)) {
                misMatch++;
            }

            if(misMatch <= 1) {
                len = r - l + 1;
            } else {
                break;
            }

            l++;
            r--;
        }

        return len >= 2 ? len : 0;
    }

    public static void main(String[] args) {
        List<Integer> bulbs = Arrays.asList(10, 20, 30, 10);
        System.out.println(sortBulbs(bulbs));

        int[] nums = {20,20,10,30,30,30};
        System.out.println(uniqueFreq(nums));
    }
}
