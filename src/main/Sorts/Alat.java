package main.Sorts;

import java.util.LinkedList;

public class Alat {
    static void printListHighlight(LinkedList<Integer> list, int idx1, int idx2,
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

    public static void timeSpent(long nanotime){
        System.out.printf("%06.2f ms%n", (nanotime) / 1_000_000.0);
    }
}
