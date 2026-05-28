package com.shrey.dsa.strings;
import java.util.*;

public class Easy1 {

    static String removeOutmostparenthesesStack(String str) {
        // str is always balanced

        Stack<Character> stk = new Stack<>();
        StringBuilder res = new StringBuilder();
        for(char ch: str.toCharArray()) {
            if(ch == '(') {
                if(!stk.isEmpty()) {
                    res.append(ch);
                }

                stk.push(ch);
            } else {
                stk.pop();

                if(!stk.isEmpty()) {
                    res.append(ch);
                }
            }
        }

        return res.toString();
    }

    static String removeOutmostparenthesesCounter(String str) {
        StringBuilder res = new StringBuilder();
        int cnt = 0;
        for(char ch: str.toCharArray()) {
            if(ch == '(') {
                if(cnt != 0) {
                    res.append(ch);
                }

                cnt++;
            } else {
                cnt--;

                if(cnt != 0) {
                    res.append(ch);
                }
            }
        }

        return res.toString();
    }

    static String reverseWords(String str) {
        StringBuilder res = new StringBuilder();

        String[] words = str.split("\\s+");
        for(int i=words.length - 1; i>=0; i--) {
            res.append(words[i]);

            if(i != 0) {
                res.append(" ");
            }
        }

        return res.toString().trim();
    }

    static String largestOddNumber(String number) {
        // find odd number from the last

        int idx = -1;
        for(int i=number.length() - 1; i>=0; i--) {
            int num = number.charAt(i) - '0';
            if(num % 2 == 1) {
                idx = i;
                break;
            }
        }

        if(idx == -1) return "";        // no odd number can be returned
        
        int i = 0;
        // skip leading zeroes
        while(i <= idx && number.charAt(i) == '0') {
            i++;
        }

        return number.substring(i, idx + 1);
    }
    static boolean areIsomorphic(String str1, String str2) {
        if(str1.length() != str2.length()) return false;

        Map<Character, Character> map1 = new HashMap<>();
        Map<Character, Character> map2 = new HashMap<>();

        for(int i=0; i<str1.length(); i++) {
            char ch1 = str1.charAt(i);
            char ch2 = str2.charAt(i);

            if(map1.containsKey(ch1) && map1.get(ch1) != ch2) {
                return false;
            }

            if(map2.containsKey(ch2) && map2.get(ch2) != ch1) return false;
            map1.put(ch1, ch2);
            map2.put(ch2, ch1);
        }
        
        return true;
    }

    static boolean anagramsFreq(String s1, String s2) {
        if(s1.length() != s2.length()) return false;

        int[] freq = new int[26];
        for(char ch: s1.toCharArray()) {
            freq[ch - 'a']++;
        }

        for(char ch: s2.toCharArray()) {
            freq[ch - 'a']--;
        }

        for(int num: freq) {
            if(num != 0) return false;
        } 

        return true;
    }

    static boolean anagramsSort(String s1, String s2) {
        char[] ch1 = s1.toCharArray();
        char[] ch2 = s2.toCharArray();

        Arrays.sort(ch1);
        Arrays.sort(ch2);

        return Arrays.equals(ch1, ch2);
    }

    static boolean anagrams(String s1, String s2) {
        if(s1.length() != s2.length()) return false;

        Map<Character, Integer> map = new HashMap<>();
        for(char ch: s1.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        for(char ch: s2.toCharArray()) {
            if(!map.containsKey(ch)) {
                return false;
            }

            map.put(ch, map.get(ch) - 1);

            if(map.get(ch) == 0) map.remove(ch);
        }

        return map.isEmpty();
    }

    static boolean stringRotationBrute(String s1, String s2) {
        for(int i=0; i<s1.length(); i++) {
            String rotated = s1.substring(i) + s1.substring(0, i);
            if(rotated.contains(s2)) return true;
        }

        return false;
    }

    static List<Character> sortCharsByFreq(String str) {
        Map<Character, Integer> map = new HashMap<>();

        for(char ch: str.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        List<Character> res = new ArrayList<>(map.keySet());

        res.sort((a, b) -> map.get(b) - map.get(a));
        return res;
    }

    static boolean stringRotation(String s1, String s2) {
        if(s1.length() != s2.length()) return false;

        String doubled = s1 + s1;
        return doubled.contains(s2);
    }
    public static void main(String[] args) {
        String str = "((()))(())";
        //System.out.println(removeOutmostparenthesesCounter(str));

        String sentence = "     a good   example   ";
        System.out.println(reverseWords(sentence));
    }
}


