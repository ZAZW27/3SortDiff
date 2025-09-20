package Sorts;

import java.util.LinkedList;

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
                System.out.println("Step " + step++ + ": Found minimum " + minValue +
                        " at position " + minIndex + ", moving to position " + i);

                // Remove the minimum element
                list.remove(minIndex);
                // Insert it at the front of the unsorted portion
                list.add(i, minValue);

                // Show the list highlighting the moved element
                printListHighlight(list, i, -1, YELLOW_BG, RESET);
            } else {
                System.out.println("Step " + step++ + ": Element " + list.get(i) +
                        " at position " + i + " is already the minimum");
                printListHighlight(list, i, -1, YELLOW_BG, RESET);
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
                int minValue = list.remove(minIndex);
                list.add(i, minValue);
            }
        }

        System.out.printf("%06.2f ms%n", (System.nanoTime() - startTime) / 1_000_000.0);
        return list;
    }
}