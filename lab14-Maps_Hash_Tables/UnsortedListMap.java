package com.mycompany.lab14.maps_hash_tables;

import java.util.ArrayList;

public class UnsortedListMap<K, V> implements MapADT<K, V> {

    private ArrayList<Entry<K, V>> list = new ArrayList<>();

    private int findEntryIndex(K key) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getKey().equals(key)) {
                return i;
            }
        }
        return -1;
    }

    public int size() {
        return list.size();
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }

    public V get(K key) {
        int i = findEntryIndex(key);
        return (i != -1) ? list.get(i).getValue() : null;
    }

    public V remove(K key) {
        int i = findEntryIndex(key);

        if (i != -1) {
            V oldValue = list.get(i).getValue();
            list.remove(i);
            return oldValue;
        }
        return null;
    }

    // O(n) time complexity
    public V put(K key, V value) {

        // 1. Search for existing key.
        int i = findEntryIndex(key);

        // 2. Update existing value and return old value.
        if (i != -1) {
            return list.get(i).setValue(value);
        }

        // 3. Add new entry and return null.
        list.add(new Entry<>(key, value));
        return null;
    }
}
