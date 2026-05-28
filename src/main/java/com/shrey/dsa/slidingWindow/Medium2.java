package com.shrey.dsa.slidingWindow;

import java.util.*;

public class Medium2 {

    static int longestSubstringCharacterReplaceOpt(String str, int k) {
        int len = str.length();
        int maxLen = 0, maxFreq = 0;
        int[] freq = new int[26];

        int right = 0, left = 0;
        while(right < len) {
            freq[str.charAt(right) - 'A']++;

            maxFreq = Math.max(maxFreq, freq[str.charAt(right) - 'A']);
            if(((right - left + 1) - maxFreq) > k) {
                // invalid window
                freq[str.charAt(left) - 'A']--;
                maxFreq = 0;
                left++;
            }

            if(((right - left + 1) - maxFreq) <= k) {
                // update window
                maxLen = Math.max(maxLen, (right - left + 1));
            }
            right++;
        }

        return maxLen;
    }

    static int longestSubstringCharacterReplaceBetter(String str, int k) {
        int len = str.length();
        int[] freq = new int[26];
        int maxfreq = 0;

        //// BAABAABBBAAA     k = 3
        int left = 0, right = 0, maxlen = 0;
        while(right < len) {
            freq[str.charAt(right) - 'A']++;
            maxfreq = Math.max(maxfreq, freq[str.charAt(right) - 'A']);

            // currSubstr length - maxFreq > k => invalid 
            while(((right - left + 1) - maxfreq) > k) {
                // remove freq 
                freq[str.charAt(left) - 'A']--;
                maxfreq = 0;
                left++;
            }

            if(((right - left + 1) - maxfreq) <= k) {
                // valid window/ substring

                // update maxlen
                maxlen = Math.max(maxlen, (right - left + 1));
            }
            right++;
        }

        return maxlen;
    }

    static int longestSubstringCharacterReplaceBrute(String str, int k) {
        int len = str.length();
        int maxlen = 0;
        
        // BAABAABBBAAA     k = 3
        for(int i=0; i<len; i++) {
            int[] freq = new int[26];
            int maxFreq = 0;
            int changes = 0;

            for(int j=i; j<len; j++) {
                // put every character in freq array
                freq[str.charAt(j) - 'A']++;

                maxFreq = Math.max(maxFreq, freq[str.charAt(j) - 'A']);

                int windowlength = j - i + 1;
                changes = windowlength - maxFreq;

                // changes => defines how many characters are required
                // to change and get maxlen of same character
                if(changes <= k) {
                    maxlen = Math.max(maxlen, j - i + 1);
                } else {
                    break;
                }
            }
        }
        
        return maxlen;
    }

    static int longestSubStringWithoutRepeatingCharBrute(String str) {
        int len = str.length();

        int maxlen = 0;
        for(int i=0; i<len; i++) {
            Set<Character> set = new HashSet<>();
            for(int j=i; j<len; j++) {
                if(set.contains(str.charAt(j))) {
     // j - i + 1 => will add current duplicate element 
                    break;
                }

                set.add(str.charAt(j));
                maxlen = Math.max(maxlen, j - i + 1);  
            }
        }

        return maxlen;
    }

    static int longestSubStringWithoutRepeatingChar(String str) {
        Set<Character> set = new HashSet<>();

        int left = 0, right = 0, maxlen = 0;
        while(right < str.length()) {
            while(set.contains(str.charAt(right))) {
                // remove until we get the substring with
                // all different characters
                set.remove(str.charAt(left));
                left++;
            }

            set.add(str.charAt(right));
            maxlen = Math.max(maxlen, right - left + 1);
            right++;
        }

        return maxlen;
    }

    static int longestSubStringWithoutRepeatingCharOpt(String str) {  // freq approach
        int len = str.length();

        int left = 0, right = 0, maxlen = 0;
        Map<Character, Integer> map = new HashMap<>();
        while(right < len) {

            char curr = str.charAt(right);

            map.put(curr, map.getOrDefault(curr, 0) + 1);

            while(map.get(curr) > 1) {
                char leftChar = str.charAt(left);

                map.put(leftChar, map.get(leftChar) - 1);
                left++;
            }

            maxlen = Math.max(maxlen, right - left + 1);
            right++;
        }

        return maxlen;
    }

    static int longestSubStringWithoutRepeatingCharOptMain(String str) {
        int len = str.length();
        Map<Character, Integer> map = new HashMap<>();

        int left = 0, right = 0, maxlen = 0;
        while(right < len) {
            // access the index

            if(map.containsKey(str.charAt(right))) {
                left = Math.max(left, map.get(str.charAt(right)) + 1);
            }

            map.put(str.charAt(right), right);
            maxlen = Math.max(maxlen, right - left + 1);
            right++;
        }

        return maxlen;
    }

    public static void main(String[] args) {
        String str = "bbbbb";
        //System.out.println(longestSubStringWithoutRepeatingCharOptMain(str));

        String str1 = "BAABAABBBAAA";
        System.out.println(longestSubstringCharacterReplaceOpt(str1, 2));
    }
}