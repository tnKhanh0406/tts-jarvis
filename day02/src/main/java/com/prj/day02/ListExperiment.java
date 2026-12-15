package com.prj.day02;

import java.util.*;

public class ListExperiment {
    public static void main(String[] args) {
        test("ArrayList", new ArrayList<>());
        test("LinkedList", new LinkedList<>());
    }

    static void test(String name, List<Integer> list) {
        for (int i = 0; i < 50_000; i++) list.add(i);

        long start = System.nanoTime();
        long sum = 0;
        for (int i = 0; i < list.size(); i++) sum += list.get(i);
        System.out.println(name + " get: " + (System.nanoTime() - start) / 1_000_000 + " ms");

        start = System.nanoTime();
        for (int i = 0; i < 10_000; i++) list.add(0, i);
        System.out.println(name + " add đầu: " + (System.nanoTime() - start) / 1_000_000 + " ms");
    }
}