package main.Sorts;

import java.util.LinkedList;

import static main.Sorts.Alat.printListHighlight;
import static main.Sorts.Alat.timeSpent;

public class Selection {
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

        for (int i = 0; i < listSize - 1; i++) {
            // Find the minimum element in the remaining unsorted array
            int minIndex = i;
            for (int j = i + 1; j < listSize; j++) {
                if (list.get(j) < list.get(minIndex)) {
                    minIndex = j;
                }
            }

            // Remove minimum element and insert it at the front of unsorted portion
            if (minIndex != i) {
                int minValue = list.get(minIndex);

                // Announce the operation
                System.out.println("Step " + step++ + ": Min val " + minValue);

                list.remove(minIndex);
                list.add(i, minValue);
                printListHighlight(list, i, -1, YELLOW_BG, RESET);
            } else {
                System.out.println("Step " + step++ + ": Element " + list.get(i) +
                        " already low valued");
                printListHighlight(list, i, -1, YELLOW_BG, RESET);
            }
        }

        timeSpent(System.nanoTime() - startTime);
        return list;
    }

    public static LinkedList<Integer> hugeSort(LinkedList<Integer> list) {
        int listSize = list.size();
        long startTime = System.nanoTime();

        for (int i = 0; i < listSize - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < listSize; j++) {
                if (list.get(j) < list.get(minIndex)) {
                    minIndex = j;
                }
            }

            if (minIndex != i) {
                int minValue = list.remove(minIndex);
                list.add(i, minValue);
            }
        }

        timeSpent(System.nanoTime() - startTime);
        return list;
    }
}