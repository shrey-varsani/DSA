package com.shrey.dsa.strings;
import java.util.*;

public class Medium1 {

    static List<Character> sortCharsByFreqFirst(String str) {
        int[] freq = new int[26];
        for(char ch: str.toCharArray()) {
            freq[ch - 'a']++;       // freq of each character

            // 0 -> a
            // 1 -> b
            // 2 -> c
        }

        Integer[] sortArr = Arrays.stream(freq).boxed().toArray(Integer[]::new);
        Arrays.sort(sortArr, Collections.reverseOrder());

        List<Character> res = new ArrayList<>();

        for(int f: sortArr) {       // f -> frequency ( in desc order )
            if(f == 0) break;
            for(int i=0; i<26; i++) {
                if(freq[i] == f) {
                    char ch = (char) (i + 'a');     // character of that index

                    for(int j=0; j<f; j++) {
                        res.add(ch);
                    }

                    freq[i] = -1;
                    break;
                }
            }
        }

        return res;
    }

    static List<Character> sortCharsByFreqSecond(String str) {
        int[] freq = new int[26];
        for(char ch: str.toCharArray()) {
            freq[ch - 'a']++;
        }

        Character[] letters = new Character[26];
        for(int i=0; i<26; i++) {
            letters[i] = (char)(i + 'a');
        }

        // sort letters[] based on freq of letters
        Arrays.sort(letters, (a, b) -> {
            if(freq[b - 'a'] != freq[a - 'a']) {
                return freq[b - 'a']- freq[a - 'a'];
            }

            return a - b;       // same freq => alphabetical order
        }); 

        List<Character> res = new ArrayList<>();

        for(char ch: letters) {
            int f = freq[ch - 'a'];
            if(f > 0) res.add(ch);
        }

        return res;
    }

    static List<Character> sortCharsByFreqBetter(String str) {
        Map<Character, Integer> map = new HashMap<>();

        for(char ch: str.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        // ch -> key, freq(int) -> value
        // sort according to value
        List<Character> res = new ArrayList<>(map.keySet());
        res.sort((a, b) -> map.get(b) - map.get(a));

        return res;
    }

    static int maxDepthOfParenthesis(String str) {
        int p = 0, max = Integer.MIN_VALUE;
        for(char ch: str.toCharArray()) {
            if(ch == '(') {
                p++;
            } else if(ch == ')') {
                p--;
            }

            // ch may be the number '1' or anything
            // so even if the number comes else will do
            // p--; without even getting close parenthesis
            // so just use conditions for open and close 

            max = Math.max(p, max);
        }

        return max;
    }

    static int romanToInt(String str) {
        // V = 5, X = 10, L = 50, C = 100, D = 500, M = 1000
        int sum = 0;

        Map<Character, Integer> map = new HashMap<>();
        map.put('I', 1);
        map.put('V', 5);
        map.put('X',10);
        map.put('L',50);
        map.put('C',100);
        map.put('D',500);
        map.put('M',1000);

        for(int i=0; i<str.length() - 1; i++) {
            if(map.get(str.charAt(i)) < map.get(str.charAt(i + 1))) {
                sum -= map.get(str.charAt(i));
            } else {
                sum += map.get(str.charAt(i));
            }
        }

        return sum + map.get((str.charAt(str.length() - 1)));
    }

    static int romanToInt2(String str) {
        int res = 0;
        int len = str.length();

        int[] arr = new int[len];
        for(int i=0; i<str.length(); i++) {
            char ch = str.charAt(i);        // changing character

            switch (ch) {
                case 'I': 
                    arr[i] = 1;
                    break;
                
                case 'V': 
                    arr[i] = 5;
                    break;
                case 'X': 
                    arr[i] = 10;
                    break;
                case 'L': 
                    arr[i] = 50;
                    break;
                case 'C': 
                    arr[i] = 100;
                    break;
                case 'D': 
                    arr[i] = 500;
                    break;

                default:
                    arr[i] = 1000;
                    break;
            }
        }

        for(int i=0; i<str.length() - 1; i++) {
            if(arr[i] < arr[i+1]) {
                res -= arr[i];
            } else {
                res += arr[i];
            }
        }

        return res += arr[len - 1];
    }

    static int stringToInteger(String str) {
        // atoi

        str = str.trim();       // remove/ignore leading spaces
        int i = 0;
        long res = 0;

        if(str.length() == 0 || i == str.length()) return 0;
        // check signs
        int sign = 1;
        // check signs
        if(str.charAt(i) == '+') {
            i++;
        } else if(str.charAt(i) == '-') {
            sign = -1;
            i++;
        }

        // iterate until the non digit comes
        while(i < str.length() && Character.isDigit(str.charAt(i))) {
            // 13 => 1 * 10 + ('3' - '0')
            
            res = (res * 10) + (str.charAt(i) - '0');

            // check for overflow or underflow
            if((res * sign) <= Integer.MIN_VALUE) return Integer.MIN_VALUE;
            if((res * sign) >= Integer.MAX_VALUE) return Integer.MAX_VALUE;
            i++;
        }

        return (int) (sign * res);
    }

    public static void main(String[] args) {
        // String str = "(1+(2*3)+((8)/4))+1";
        // System.out.println(maxDepthOfParenthesis(str));

        String str = "-0231-01";        // -231 => calculation will remove leading 0 befoer 231 
        System.out.println(stringToInteger(str));

    }
}
