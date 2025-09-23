package main.Sorts;

import java.util.LinkedList;
import static main.Sorts.Alat.printListHighlight;
import static main.Sorts.Alat.timeSpent;

public class Bubble {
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
        for (int i = 0; i < listSize; i++) {
            boolean swapped = false;
            for (int j = 0; j < listSize - i - 1; j++) {
                int first = list.get(j);
                int second = list.get(j + 1);
                if (first > second) {
                    // Announce the swap
                    System.out.println("Step " + step++ + ": Swapping " + first + " and " + second);

                    // Swap directly in the linked list
                    list.set(j, second);
                    list.set(j + 1, first);
                    swapped = true;

                    // Show the list highlighting the swapped elements
                    printListHighlight(list, j, j + 1, YELLOW_BG, RESET);
                }
            }

            if (!swapped) {
                break; // already sorted
            }
        }

        timeSpent(System.nanoTime() - startTime);
        return list;
    }

    public static LinkedList<Integer> hugeSort(LinkedList<Integer> list) {
        int listSize = list.size();
        long startTime = System.nanoTime();

        while(true){
            boolean swapped = false;

            for (int i = 0; i < listSize - 1; i++) {
                if (list.get(i) > list.get(i + 1)) {
                    list.set(i, list.get(i + 1));
                    list.set(i + 1, list.get(i));
                    swapped = true;
                }
            }

            if(!swapped){
                break;
            }
        }

        timeSpent(System.nanoTime() - startTime);
        return list;
    }

}
