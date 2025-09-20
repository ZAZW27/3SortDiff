import Sorts.Bubble;
import Sorts.Insertion;
import Sorts.Selection;

import java.util.LinkedList;
import java.util.Random;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Random rand = new Random();
        int jumlah_perulangan = 1000;
        Boolean isDupeable = false;
        LinkedList<Integer> numbers = new LinkedList<Integer>();
        if(isDupeable){
            dupes(numbers, rand,  jumlah_perulangan);
        }else{
            noDupes(numbers, rand,  jumlah_perulangan);
        }

        LinkedList<Integer> numbers2 = new LinkedList<>(numbers);
        LinkedList<Integer> numbers3 = new LinkedList<>(numbers);

        System.out.print("Bubble Sort: ");
        Bubble.sort(numbers);
        System.out.print("Selection sort: ");
        Selection.sort(numbers2);
        System.out.print("Insertion sort: ");
        Insertion.sort(numbers3);
    }

    public static LinkedList<Integer> noDupes(LinkedList<Integer> list, Random rand,  int jumlah){
        for (int i = 0; i < jumlah; i++) {
            int ranNum = rand.nextInt(10000);
            if (!list.contains(ranNum)) {
                list.add(ranNum);
            }else{
                i--;
            }
        }
        return list;
    }

    public static void dupes(LinkedList<Integer> list, Random rand, int jumlah){
        for (int i = 0; i < jumlah; i++) {
            list.add(rand.nextInt(100));
        }
    }
}