package com.mycompany.lab14.maps_hash_tables;

public class SeparateChainingMapDriver {

    public static void main(String[] args) {

        SeparateChainingMap<String, Integer> map =
                new SeparateChainingMap<>();

        System.out.println("Separate Chaining Hash Map Test");
        System.out.println("-------------------------------");

        System.out.println("Collision demonstration:");
        System.out.println("A bucket: " + Math.abs("A".hashCode() % 11));
        System.out.println("L bucket: " + Math.abs("L".hashCode() % 11));
        System.out.println("W bucket: " + Math.abs("W".hashCode() % 11));

        System.out.println("\nInsertion:");
        System.out.println("put(A, 100): " + map.put("A", 100));
        System.out.println("put(L, 200): " + map.put("L", 200));
        System.out.println("put(W, 300): " + map.put("W", 300));

        System.out.println("\nRetrieval:");
        System.out.println("get(A): " + map.get("A"));
        System.out.println("get(L): " + map.get("L"));
        System.out.println("get(W): " + map.get("W"));

        System.out.println("\nUpdate:");
        System.out.println("put(L, 250): " + map.put("L", 250));
        System.out.println("get(L): " + map.get("L"));

        System.out.println("\nRemoval:");
        System.out.println("remove(A): " + map.remove("A"));
        System.out.println("get(A): " + map.get("A"));
        System.out.println("get(W): " + map.get("W"));
        System.out.println("Size: " + map.size());
    }
}
