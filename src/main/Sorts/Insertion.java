package main.Sorts;

import java.util.LinkedList;
import static main.Sorts.Alat.printListHighlight;
import static main.Sorts.Alat.timeSpent;

public class Insertion {
    public static void sort(LinkedList<Integer> list) {
        if(list.size() > 10){
            hugeSort(list);
        }else{
            smallSort(list);
        }
    }

    public static LinkedList<Integer> smallSort(LinkedList<Integer> list) {
        System.out.println("======== Original list ========");
        System.out.println(list);
        System.out.println("===============================");
        int listSize = list.size();
        int step = 1;

        // ANSI colour codes (reset at the end)
        final String YELLOW_BG = "\u001B[33m";
        final String RESET = "\u001B[0m";

        long startTime = System.nanoTime();

        for (int i = 1; i < listSize; i++) {
            int key = list.get(i);
            int j = i - 1;
            System.out.println("Step " + step++ + ": Arrange " + key);

            while (j >= 0 && list.get(j) > key) {
                list.set(j + 1, list.get(j));
                j = j - 1;
            }
            list.set(j + 1, key);

            printListHighlight(list, j + 1, -1, YELLOW_BG, RESET);
        }

        timeSpent(System.nanoTime() - startTime);
        return list;
    }

    public static LinkedList<Integer> hugeSort(LinkedList<Integer> list) {
        int listSize = list.size();
        long startTime = System.nanoTime();

        for (int i = 1; i < listSize; i++) {
            int key = list.get(i);
            int j = i - 1;
            while (j >= 0 && list.get(j) > key) {
                list.set(j + 1, list.get(j));
                j = j - 1;
            }
            list.set(j + 1, key);
        }

        timeSpent(System.nanoTime() - startTime);
        return list;
    }
}