package main.Sorts;

import main.node.linkedlist;
import main.node.node;
import static main.Sorts.Alat.timeSpent;

public class Bubble {
    public static void sort(linkedlist list) {
        if(list.size() > 10){
//            System.out.println("huge");
            hugeSort(list);
        }else{
//            System.out.println("Small");
            smallSort(list);
        }
    }

    public static linkedlist smallSort(linkedlist list) {
        System.out.println("======== Original list ========");
        displayList(list);
        System.out.println("\n===============================");
        int step = 1;

        // ANSI colour codes
        final String YELLOW_BG = "\u001B[33m";
        final String RESET = "\u001B[0m";

        long startTime = System.nanoTime();

        // OPTIMASI: Pakai array untuk akses cepat
        node[] nodes = new node[list.size()];
        node temp = list.first;
        for (int i = 0; i < nodes.length; i++) {
            nodes[i] = temp;
            temp = temp.getnext();
        }

        // Bubble sort dengan array indexing
        for (int i = 0; i < nodes.length; i++) {
            boolean swapped = false;
            for (int j = 0; j < nodes.length - i - 1; j++) {
                int first = nodes[j].getdata();
                int second = nodes[j + 1].getdata();

                if (first > second) {
                    System.out.println("Step " + step++ + ": Swapping " + first + " and " + second);

                    // Swap data langsung
                    nodes[j].setdata(second);
                    nodes[j + 1].setdata(first);
                    swapped = true;

                    printListHighlight(list, j, j + 1, YELLOW_BG, RESET);
                    System.out.println();
                }
            }

            if (!swapped) {
                break; // Sudah sorted
            }
        }

        timeSpent(System.nanoTime() - startTime);
        return list;
    }

    public static linkedlist hugeSort(linkedlist list) {
        long startTime = System.nanoTime();

        if (list.size() <= 1) {
            timeSpent(System.nanoTime() - startTime);
            return list;
        }

        // OPTIMASI: Array untuk akses O(1)
        node[] nodes = new node[list.size()];
        node temp = list.first;
        for (int i = 0; i < nodes.length; i++) {
            nodes[i] = temp;
            temp = temp.getnext();
        }

        // Bubble sort super cepat
        for (int i = 0; i < nodes.length; i++) {
            boolean swapped = false;

            for (int j = 0; j < nodes.length - i - 1; j++) {
                if (nodes[j].getdata() > nodes[j + 1].getdata()) {
                    // Swap data
                    int tempData = nodes[j].getdata();
                    nodes[j].setdata(nodes[j + 1].getdata());
                    nodes[j + 1].setdata(tempData);
                    swapped = true;
                }
            }

            if (!swapped) {
                break;
            }
        }

        timeSpent(System.nanoTime() - startTime);
        return list;
    }

    // Helper methods
    private static void displayList(linkedlist list) {
        System.out.print("[");
        node temp = list.first;
        boolean first = true;
        while (temp != null) {
            if (!first) {
                System.out.print(", ");
            }
            System.out.print(temp.getdata());
            temp = temp.getnext();
            first = false;
        }
        System.out.print("]");
    }

    private static void printListHighlight(linkedlist list, int pos1, int pos2, String colorCode, String resetCode) {
        System.out.print("[");
        node temp = list.first;
        int index = 0;
        boolean first = true;

        while (temp != null) {
            if (!first) {
                System.out.print(", ");
            }

            if (index == pos1 || index == pos2) {
                System.out.print(colorCode + temp.getdata() + resetCode);
            } else {
                System.out.print(temp.getdata());
            }

            temp = temp.getnext();
            index++;
            first = false;
        }
        System.out.print("]");
    }
}