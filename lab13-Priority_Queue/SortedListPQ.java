package com.mycompany.lab13.priority_queue;


import java.util.LinkedList;

public class SortedListPQ<K extends Comparable<K>, V>
        implements PriorityQueue<K, V> {

    private LinkedList<MyEntry<K, V>> list = new LinkedList<>();

    @Override
    public boolean isEmpty() {
        return list.isEmpty();
    }

    @Override
    public void insert(K key, V value) {
        MyEntry<K, V> newEntry = new MyEntry<>(key, value);

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).compareTo(newEntry) > 0) {
                list.add(i, newEntry);
                return;
            }
        }

        list.addLast(newEntry);
    }

    @Override
    public MyEntry<K, V> min() {
        return isEmpty() ? null : list.getFirst();
    }

    @Override
    public MyEntry<K, V> removeMin() {
        return isEmpty() ? null : list.removeFirst();
    }
}
