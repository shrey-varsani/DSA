package com.shrey.dsa.graph.graph;

import java.util.*;

public class WordLadder2Optimal {

    String b;
    Map<String, Integer> map = new HashMap<>();

    List<List<String>> result = new ArrayList<>();

    public List<List<String>> wordLadder2LeetCode(String beginWord, String endWord, List<String> wordList) {
        Set<String> set = new HashSet<>();
        for(String word: wordList) {
            set.add(word);
        }

        b = beginWord;

        Queue<String> que = new LinkedList<>();
        que.offer(beginWord);
        // count min no of steps for the shortest path
        map.put(beginWord, 1);


        int len = beginWord.length();
        set.remove(beginWord);

        while(!que.isEmpty()) {
            String word = que.poll();

            int currSteps = map.get(word);
            if(word.equals(endWord)) break;     // found solution

            for(int i=0; i<len; i++) {
                for(char ch='a'; ch<='z'; ch++) {
                    char[] replacedWord = word.toCharArray();

                    replacedWord[i] = ch;
                    String newWord = new String(replacedWord);

                    if(set.contains(newWord)) {
                        que.offer(newWord);
                        set.remove(newWord);

                        map.put(newWord, currSteps + 1);
                    }
                }
            }
        }

        if(map.containsKey(endWord)) {
            List<String> sequence = new ArrayList<>();
            sequence.add(endWord);
            dfs(endWord, sequence);
        }

        return result;
    }

    public void dfs(
        String word, 
        List<String> list
    ) {
        if(word.equals(b)) {
            List<String> dup = new ArrayList<>(list);
            Collections.reverse(dup);
            result.add(dup);
            return;
        }

        int steps = map.get(word);
        
        for(int i=0; i<word.length(); i++) {
            for(char ch='a'; ch<='z'; ch++) {
                char[] replacedWord = word.toCharArray();
                replacedWord[i] = ch;

                String newWord = new String(replacedWord);

                if(map.containsKey(newWord) && 
                   map.get(newWord) + 1 == steps) {
                    list.add(newWord);
                    dfs(newWord, list);
                    
                    // backtracking
                    list.remove(list.size() - 1);
                }
            }
        }
    }
}
