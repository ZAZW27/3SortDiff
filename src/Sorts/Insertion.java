package Sorts;

import java.util.LinkedList;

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

            // Announce the element being inserted
            System.out.println("Step " + step++ + ": Inserting " + key + " into sorted portion");

            // Move elements of list[0..i-1] that are greater than key to one position ahead
            while (j >= 0 && list.get(j) > key) {
                list.set(j + 1, list.get(j));
                j = j - 1;
            }
            list.set(j + 1, key);

            // Show the list highlighting the inserted element
            printListHighlight(list, j + 1, -1, YELLOW_BG, RESET);
        }

        System.out.printf("%06.2f ms%n", (System.nanoTime() - startTime) / 1_000_000.0);
        return list;
    }

    private static void printListHighlight(LinkedList<Integer> list, int idx1, int idx2,
                                           String colour, String reset) {
        StringBuilder sb = new StringBuilder("[");
        for (int k = 0; k < list.size(); k++) {
            if (k == idx1 || k == idx2) {
                sb.append(colour).append(list.get(k)).append(reset);
            } else {
                sb.append(list.get(k));
            }
            if (k != list.size() - 1) sb.append(", ");
        }
        sb.append("]");
        System.out.println(sb.toString());
    }

    public static LinkedList<Integer> hugeSort(LinkedList<Integer> list) {
        int listSize = list.size();
        long startTime = System.nanoTime();

        for (int i = 1; i < listSize; i++) {
            int key = list.get(i);
            int j = i - 1;

            // Move elements of list[0..i-1] that are greater than key to one position ahead
            while (j >= 0 && list.get(j) > key) {
                list.set(j + 1, list.get(j));
                j = j - 1;
            }
            list.set(j + 1, key);
        }

        System.out.printf("%06.2f ms%n", (System.nanoTime() - startTime) / 1_000_000.0);
        return list;
    }
}