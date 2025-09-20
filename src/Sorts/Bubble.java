package Sorts;

import java.util.LinkedList;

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

        for (int i = 0; i < listSize; i++) {
            boolean swapped = false;
            for (int j = 0; j < listSize - i - 1; j++) {
                if (list.get(j) > list.get(j + 1)) {
                    int temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                    swapped = true;
                }
            }

            if (!swapped) break;
        }

        System.out.printf("%06.2f ms%n", (System.nanoTime() - startTime) / 1_000_000.0);
        return list;
    }

}
