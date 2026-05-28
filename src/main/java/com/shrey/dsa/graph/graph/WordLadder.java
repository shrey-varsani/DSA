package com.shrey.dsa.graph.graph;

import java.util.*;

class WordStep {
    String word;
    int steps;

    public WordStep(String word, int steps) {
        this.word = word;
        this.steps = steps;
    }
}

public class WordLadder {

    public int wordLadder(String initWord, String targetWord, List<String> wordList) {
        int steps = 0;

        Queue<WordStep> que = new LinkedList<>();

        Set<String> set = new HashSet<>();
        for(String word: wordList) {
            set.add(word);
        }

        que.offer(new WordStep(initWord, 1));
        while(!que.isEmpty()) {
            WordStep pair = que.poll();

            String currWord = pair.word;
            int currSteps = pair.steps;

            if(currWord.equals(targetWord)) return currSteps;

            // not match
            // put neighbours of currWord in que

            // replace every character in current word of que
            
            // iterating over word
            for(int i=0; i<currWord.length(); i++) {
                // replacing character from 'a' to 'z'
                for(char ch='a'; ch<='z'; ch++) {
                    /*
                    currWord => String => Immutable => change currWord into char[]
                    replace characters => create a new String => match with targetWord
                    */

                   char[] replacedWord = currWord.toCharArray();
                   // replace character
                   replacedWord[i] = ch;

                   // create new String of this 
                   String newWord = new String(replacedWord);
                   // match
                   if(set.contains(newWord)) {
                      que.offer(new WordStep(newWord, currSteps + 1));
                      set.remove(newWord);
                   }
                }
            }
        }
        return steps;
    }

    public static void main(String[] args) {
        String beginWord = "hit", endWord = "cog";
        List<String> wordList = new ArrayList<>(
            Arrays.asList("hot","dot","dog","lot","log","cog")
        );

        WordLadder word = new WordLadder();
        System.out.println(word.wordLadder(beginWord, endWord, wordList));
    }
}