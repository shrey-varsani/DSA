package com.shrey.dsa.graph.graph;

import java.util.*;

public class AccountsMerge {

    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        int len = accounts.size();
        Map<String, Integer> map = new HashMap<>();

        DSU set = new DSU(len);
        for(int i=0; i<len; i++) {
            // name => 0th idx
            // emails => from 1st index

            for(int j=1; j<accounts.get(i).size(); j++) {
                String mail = accounts.get(i).get(j);
                if(map.containsKey(mail)) {
                    // union by nodes
                    // nodes => indices 
                    // i => parent index
                    // map.get(mail) => returns integer => eventully node
                    set.unionBySize(i, map.get(mail));
                } else {
                    map.put(mail, i);       // put first index or the recent first
                }
            }
        }

        List<String>[] mergeMail = new ArrayList[len];
        for(int i=0; i<len; i++) {
            mergeMail[i] = new ArrayList<String>(); // initialize
        }

        for(var it: map.entrySet()) {
            String mail = it.getKey();  // key => String
            
            // ultimate parent of current node
            int node = set.findUParent(it.getValue());  // value => Integer
            mergeMail[node].add(mail);
        }

        List<List<String>> res = new ArrayList<>();
        for(int i=0; i<len; i++) {
            if(mergeMail[i].size() == 0) continue;

            Collections.sort(mergeMail[i]);

            // add name for the result 
            // new Arraylist => add name in 0th idx and add list of emails
            List<String> temp = new ArrayList<>();
            temp.add(accounts.get(i).get(0));
            for(String it: mergeMail[i]) {
                temp.add(it);
            }

            res.add(temp);
        }
        
        return res;
    }
}
