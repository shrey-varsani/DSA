package com.shrey.dsa.graph.graph;

import java.util.*;

public class Alien_dictionary {
    public String findOrder(String[] words) {

        /*
        identify through traversal of streams
        
        store in topo sort
        
        traversal in min length of curr two streams
        two pointers i and i+1
        */
        
        int K = 26;
        
        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0; i<K; i++) {
           adj.add(new ArrayList<>()); 
        }
        
        for(int i=0; i<words.length-1; i++) {
            String first = words[i];
            String second = words[i+1];
            boolean found = false;
            
            int min = Math.min(first.length(), second.length());
            
            for(int ptr=0; ptr<min; ptr++) {
                if(first.charAt(ptr) != second.charAt(ptr)) {
                    adj.get(first.charAt(ptr) - 'a')
                       .add(second.charAt(ptr) - 'a');
                    found = true;
                    break;
                }
            }
            
            if(!found && first.length() > second.length()) return "";
        }
        
        // pass this adj list to make a topo sort 
        List<Integer> res = toposort(adj, K);
        
        // Integer List to string
        StringBuilder sb = new StringBuilder();
        for(int i: res) {
            sb.append((char)(i + 'a'));
        }
        
        return sb.toString();
        
    }
    
    public List<Integer> toposort(List<List<Integer>> adj, int K) {
        List<Integer> res = new ArrayList<>();
        Queue<Integer> que = new LinkedList<>();
        int[] degree = new int[K];
        
        for(int i=0; i<K; i++) {
            for(int it: adj.get(i)) {
                degree[it]++;
            }
        }
        
        for(int i=0; i<K; i++) {
            if(degree[i] == 0) {
                que.offer(i);
            }
        }
        
        while(!que.isEmpty()) {
            int curr = que.poll();
            res.add(curr);
            
            for(int it: adj.get(curr)) {
                degree[it]--;
                
                if(degree[it] == 0) que.offer(it);
            }
        }
        
        return res;
    }
}