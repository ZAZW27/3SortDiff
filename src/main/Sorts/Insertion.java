package main.Sorts;

import main.node.linkedlist;
import main.node.node;
import static main.Sorts.Alat.timeSpent;

public class Insertion {
    public static void sort(linkedlist list) {
        if(list.size() > 10){
            hugeSort(list);
        }else{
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

        if (list.first == null || list.first.getnext() == null) {
            timeSpent(System.nanoTime() - startTime);
            return list;
        }

        // OPTIMASI: Pakai array untuk akses cepat ke node
        node[] nodes = new node[list.size()];
        node temp = list.first;
        for (int i = 0; i < nodes.length; i++) {
            nodes[i] = temp;
            temp = temp.getnext();
        }

        // Insertion sort dengan array indexing
        for (int i = 1; i < nodes.length; i++) {
            int key = nodes[i].getdata();
            int j = i - 1;

            System.out.println("Step " + step++ + ": Arrange " + key);

            // Geser elemen yang lebih besar ke kanan
            while (j >= 0 && nodes[j].getdata() > key) {
                nodes[j + 1].setdata(nodes[j].getdata());
                j--;
            }
            nodes[j + 1].setdata(key);

            printListHighlight(list, j + 1, -1, YELLOW_BG, RESET);
            System.out.println();
        }

        timeSpent(System.nanoTime() - startTime);
        return list;
    }

    public static linkedlist hugeSort(linkedlist list) {
        long startTime = System.nanoTime();

        if (list.first == null || list.first.getnext() == null) {
            timeSpent(System.nanoTime() - startTime);
            return list;
        }

        // OPTIMASI: Pakai array untuk akses O(1)
        node[] nodes = new node[list.size()];
        node temp = list.first;
        for (int i = 0; i < nodes.length; i++) {
            nodes[i] = temp;
            temp = temp.getnext();
        }

        // Insertion sort super cepat
        for (int i = 1; i < nodes.length; i++) {
            int key = nodes[i].getdata();
            int j = i - 1;

            while (j >= 0 && nodes[j].getdata() > key) {
                nodes[j + 1].setdata(nodes[j].getdata());
                j--;
            }
            nodes[j + 1].setdata(key);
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