package com.shrey.dsa.heaps;

import java.util.*;

public class Heaps<T extends Comparable<T>> {
    private ArrayList<T> list;

    public Heaps() {
        list = new ArrayList<>();
    }

    private void swap(int first, int second) {
        T temp = list.get(first);
        list.set(first, list.get(second));
        list.set(second, temp);
    }

    private int parent(int idx) {
        return (idx - 1) / 2;
    }

    private int left(int idx) { return 2 * idx + 1; }
    private int right(int idx) { return 2 * idx + 2; }

    private void insert(T val) {
        // add first and then do upheap
        // upheap => arrange in order that follows the rules of Heap
        list.add(val);

        upheap(list.size() - 1);
    }

    private void upheap(int idx) {
        // get parent first => compare then the values 
        if(idx == 0) return;        // at root of tree
        int p = parent(idx);

        // child < parent => swap and move pointer as well
        if(list.get(idx).compareTo(list.get(p)) < 0) {
            swap(idx, p);
            upheap(p);      // check for the parent index now 
            // after swapping child and parent 
            // child will be at parent pos. so compare that child(which is now parent) to further it's parent
        }
    }

    private T remove() throws Exception {
        if(list.isEmpty()) {
            throw new Exception("Removing from an empty heap");
        }

        T temp = list.get(0);
        // swap last element to the first element 
        // then do downheap

        T last = list.remove(list.size() - 1);
        if(!list.isEmpty()) {
            list.set(0, last);
            downheap(0);
        }

        return temp;
    }

    private void downheap(int idx) {
        int min = idx;
        int left = left(idx);
        int right = right(idx);

        if(left < list.size() && list.get(min).compareTo(list.get(left)) > 0) {
            min = left;
        }

        if(right < list.size() && list.get(min).compareTo(list.get(right)) > 0) {
            min = right;
        }

        if(min != idx) {    // either left or right child is smaller 
            swap(min, idx);
            downheap(min);
        }
    }
}