package com.shrey.dsa.strings;
import java.util.*;

public class Medium2 {
    static int noOfSubstringsForKDistinct(String str, int k) {
        return noOfSubstringsForExactlyk(str, k) - 
        noOfSubstringsForExactlyk(str, k - 1);
    }

    static int noOfSubstringsForExactlyk(String str, int k) {
        int right = 0, left = 0;
        int res = 0;
        Map<Character, Integer> map = new HashMap<>();
        while(right < str.length()) {
            map.put(str.charAt(right), map.getOrDefault(str.charAt(right), 0) + 1);

            // map size => k distinct characters
            while(map.size() > k) {
                char leftChar = str.charAt(left);
                map.put(leftChar, map.get(leftChar) - 1);

                if(map.get(leftChar) == 0) map.remove(leftChar);
                left++;
            }

            // map size == k
            res += (right - left + 1);
            /*
             * Explanation
             * Suppose you’re currently at index right, 
             * and the window [left, right] is valid 
             * (has ≤ k distinct chars).

            Then, every substring ending at right and 
            starting anywhere between left and right is also 
            valid.
             */
            right++;
        }

        return res;
    }

    static int sumOfAllBeautyStrings(String str) {
        int count = 0;
        for(int i=0; i<str.length(); i++) {
            int[] freq = new int[26];
            for(int j=i; j<str.length(); j++) {
                char curr = str.charAt(j);

                freq[curr - 'a']++;

                int maxFreq = Integer.MIN_VALUE;
                int minFreq = Integer.MAX_VALUE;

                for(int f: freq) {
                    // find min and max freq for curr substring
                    if(f > 0) {
                        maxFreq = Math.max(maxFreq, f);
                        minFreq = Math.min(minFreq, f);
                    }
                    
                }

                // for current substring
                count += (maxFreq - minFreq);
            }
        }

        return count;
    }

    public static void main(String[] args) {
        String str = "pqpqs";
        System.out.println(noOfSubstringsForKDistinct(str, 2));

    }
}
