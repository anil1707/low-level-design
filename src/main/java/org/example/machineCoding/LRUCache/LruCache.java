package org.example.machineCoding.LRUCache;

import java.util.HashMap;
import java.util.Map;

public class LruCache {

    int capacity;
    Map<Integer, Node> map;
    Node head;
    Node tail;

    public LruCache(int capacity) {
        this.capacity = capacity;
        this.map = new HashMap<>(capacity);

//        dummy nodes
        head = new Node(-1, -1);
        tail = new Node(-1, -1);
        head.next = tail;
        tail.next = head;

    }

    public int get(int key) {

        if(!map.containsKey(key)){
            return  -1;
        }

        Node node = map.get(key);
        removeNode(node);
        addToHead(node);

        return node.val;

    }

    public void put(int key, int value) {

        if(map.containsKey(key)){
            Node node = map.get(key);

            node.val = value;
            removeNode(node);
            addToHead(node);
            return;
        }

        Node node = new Node(key, value);
        map.put(key, node);
        addToHead(node);

        if(map.size() > capacity){
            Node lruNode = tail.pre;
            removeNode(lruNode);
            map.remove(lruNode.key);
        }

    }

    private void removeNode(Node node){
        Node prevNode = node.pre;
        Node nexNode = node.next;
        prevNode.next = nexNode;
        nexNode.pre = prevNode;
    }

    private void addToHead(Node node){
        Node nextNode = head.next;
        node.next = nextNode;
        node.pre = head;

        head.next = node;
        nextNode.pre = node;
    }
}
