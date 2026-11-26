package org.example.machineCoding.lruCache;

public class Node {
    int val;
    int key;
    Node pre;
    Node next;

    public Node(int key, int val){
        this.key = key;
        this.val = val;
    }
}
