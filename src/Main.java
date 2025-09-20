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
        LinkedList<Integer> numbers = new LinkedList<Integer>();

        for (int i = 0; i < 1000; i++) {
            numbers.add(rand.nextInt(100));
        }

//        System.out.println(numbers);
    //    Bubble.sort(numbers);
        // Insertion.sort(numbers);
    //    Selection.sort(numbers);
    }
}