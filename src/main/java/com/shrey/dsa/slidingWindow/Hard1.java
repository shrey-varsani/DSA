package com.shrey.dsa.slidingWindow;

import java.util.*;

public class Hard1 {

    static String minimumWindowSubsequence(String s, String t) {     //abcdebdde   bde
        int m = t.length();
        int minLen = Integer.MAX_VALUE, startIdx = -1;

        int i=0;
        while(i < s.length()) {

            int j=0;
            while(i < s.length()) {

                // match elements at i and j index
                if(s.charAt(i) == t.charAt(j)) {
                    j++;
    
                    if(j == m) break;       // pattern matched
                }
                i++;
            }

            // if there is not matched
            if(j < m) break;

            // start shrinking the window
            j = m-1;
            int end = i;        // last index in string s of matched pattern 
            while(i >= 0) {
                if(s.charAt(i) == t.charAt(j)) {
                    j--;

                    if(j < 0) break;    // pattern matched
                }

                i--;
                // i will be the first index in s from which pattern matching will start
            }

            int start = i;
            if(end - start + 1 < minLen) {
                minLen = end - start + 1;
                startIdx = start;
            }

            i = start + 1;          // start next check
        }

        return startIdx == -1 ? "": s.substring(startIdx, startIdx + minLen);
    }

    static String minimumWindowSubstring(String s, String t) {
        int n = s.length();
        int m = t.length();

        int right = 0, left = 0, minLen = Integer.MAX_VALUE;
        int count = 0, startIdx = -1;
        int[] freq = new int[256];

        for(int i=0; i<m; i++) {
            freq[s.charAt(i)]++;
        }

        while(right < n) {
            if(freq[s.charAt(right)] > 0) {
                count++;
            }
            
            freq[s.charAt(right)]--;

            while(count == m) {
                if(right - left + 1 < minLen) {
                    minLen = right - left + 1;
                    startIdx = left;
                }
                freq[s.charAt(left)]++;
                if(freq[s.charAt(left)] > 0) {
                    count--;
                }

                left++;
            }
            right++;
        }

        return startIdx == -1 ?"": s.substring(startIdx, startIdx + minLen);
    }

    static String minimumWindowSubstringBrute(String s, String t) {
        int n = s.length();
        int m = t.length();
        int minLen = Integer.MAX_VALUE, startIdx = -1;

        for(int i=0; i<n; i++) {
            int[] freq = new int[256];

            for(int j=0; j<m; j++) {
                freq[t.charAt(j)]++;
            }

            int count = 0;

            for(int j=i; j<n; j++) {
                if(freq[s.charAt(j)] > 0) {
                    count++;
                }

                freq[s.charAt(j)]--;

                if(count == m) {
                    // found match
                    if(j - i + 1 < minLen) {
                        minLen = j - i + 1;
                        startIdx = i;
                        break;
                    }
                }
            }
        }

        return startIdx == -1? "": s.substring(startIdx, startIdx + minLen);
    }

    static int longestSubStrWithKDistChars(String str, int k) {
        int len = str.length();

        int l = 0, r = 0, maxLen = 0;
        Map<Character, Integer> map = new HashMap<>();
        while(r < len) {

            map.put(str.charAt(r), map.getOrDefault(str.charAt(r), 0) + 1);

            while(map.size() > k) {
                char curr = str.charAt(l);

                map.put(curr, map.get(curr) - 1);
                if(map.get(curr) == 0) {
                    map.remove(curr);
                }

                l++;
            }

            maxLen = Math.max(maxLen, r - l + 1);
            r++;
        }

        return maxLen;
    }
    public static void main(String[] args) {
        String str = "abcddefg";
        int k = 3;
        //System.out.println(longestSubStrWithKDistChars(str, k));

        String s = "abcdebdde";
        String t = "bde";
        System.out.println(minimumWindowSubsequence(s, t));
    }
}

