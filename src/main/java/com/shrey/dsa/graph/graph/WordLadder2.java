package com.shrey.dsa.graph.graph;

import java.util.*;
public class WordLadder2 {
    public List<List<String>> wordLadder2(String beginWord, String targetWord, List<String> wordList) {

        // res list is the list consist of multiple sequences
        Queue<List<String>> que = new LinkedList<>();
        Set<String> wordSet = new HashSet<>();
        for(String word: wordList) wordSet.add(word);

        List<String> list = new ArrayList<>();
        list.add(beginWord);
        que.offer(list);

        List<String> usedOnLevel = new ArrayList<>();  // keep track of words at current level
        // to decide which of these have to be removed 

        List<List<String>> result = new ArrayList<>();

        int level = 0;
        while(!que.isEmpty()) {
            List<String> currList = que.poll();

            if(currList.size() > level) {   
                /*
                we have got on next level so remove previous words from wordSet
                 */
                level++;

                // remove all words of the currList from set
                for(String word: usedOnLevel) {

                    /*
                    hit → hot → dot → dog → cog
                             ↘ lot → log ↗
                    */
                    wordSet.remove(word);
                }
            }

            // pick the last word of the current sequence 
            String lastWordOfSeq = currList.get(currList.size() - 1);
            if(lastWordOfSeq.equals(targetWord)) {
                // we got the right sequence 

                // now add in res list 
                if(result.size() == 0) result.add(currList);
                // if already another list exists with different path 
                // but same target word at the end
                // add in to result list => we want all possible paths

                // the only way to check is to match length of both lists
                // we can't check whole sequence 
                else if(result.get(0).size() == currList.size()) result.add(currList);
            }

            // otherwise 
            // main work

            // pick the last word 
            for(int i=0; i<lastWordOfSeq.length(); i++) {
                // replace characters
                for(char ch='a'; ch<='z'; ch++) {
                    // char array
                    char[] replacedWord = lastWordOfSeq.toCharArray();
                    replacedWord[i] = ch;

                    // convert to string to check
                    String newWord = new String(replacedWord);

                    // check in the set
                    if(wordSet.contains(newWord)) {
                        currList.add(newWord);      // part of path
                        List<String> tempList = new ArrayList<>(currList);
                        que.add(tempList);

                        // add current newWord into usedOnLevel list
                        usedOnLevel.add(newWord);

                        // to avoid same paths => do backtracking => remove the last word
                        currList.remove(currList.size() - 1);
                    }
                }
            }
        }

        return result;
    }

    public static void main(String[] args) {
        List<String> wordList = Arrays.asList("pat", "bot", "pot", "poz", "coz");
        String beginWord = "bat", endWord = "coz";
        
        for(List<String> list: new WordLadder2().wordLadder2(beginWord, endWord, wordList)) {
            System.out.print(list);
        }
    }
}
