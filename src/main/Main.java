package main;

import main.Sorts.Bubble;
import main.Sorts.Selection;
import main.Sorts.Insertion;
import main.node.linkedlist;
import main.node.node;

import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();

        System.out.println("Masukkan banyaknya nilai dalam list!:\njika nilai > 10, akan otomatis melakukan test kecepatan!");
        int jumlah_perulangan = input.nextInt();

        System.out.println("Apakah nilai dalam list dapat duplicate? [y/n]: ");
        String answer = input.next().trim().toLowerCase();
        Boolean isDupeable = answer.equals("y");

        System.out.println("=====> Membuat angka random!");

        linkedlist numbers = new linkedlist();
        if(isDupeable){
            dupes(numbers, rand, jumlah_perulangan);
        }else{
            noDupes(numbers, rand, jumlah_perulangan);
        }
        linkedlist numbers1 = copyLinkedList(numbers);
        linkedlist numbers2 = copyLinkedList(numbers);
        linkedlist numbers3 = copyLinkedList(numbers);
        System.out.println("=====> Angka random berhasil dibuat");

        if (jumlah_perulangan <= 10){
            Scanner option = new Scanner(System.in);
            System.out.println("=================\n1. Bubble sort\n2. Selection sort\n3. Insertion sort\n=================");
            System.out.print("Pilih sort method: ");
            int sortChoise = option.nextInt();
            System.out.println("----------------------------------------------------------------------------------------------------");
            switch (sortChoise) {
                case 1:
                    Bubble.sort(numbers1);
                    break;
                case 2:
                    Selection.sort(numbers2);
                    break;
                case 3:
                    Insertion.sort(numbers3);
                    break;
                default:
                    System.out.println("Whooops salah nomor jadi pake bubble aja");
                    Bubble.sort(numbers);
            }
            return;
        }

        System.out.println("\n=====> Test sort's speed\n-------------------------------");
        System.out.print("Bubble Sort       :");
        Bubble.sort(numbers1);
        System.out.print("Selection sort    :");
        Selection.sort(numbers2);
        System.out.print("Insertion sort    :");
        Insertion.sort(numbers3);
        System.out.println("-------------------------------");
    }

    // Method to check if linkedlist contains a value
    public static boolean contains(linkedlist list, int value) {
        node temp = list.first;
        while (temp != null) {
            if (temp.getdata() == value) {
                return true;
            }
            temp = temp.getnext();
        }
        return false;
    }

    public static linkedlist noDupes(linkedlist list, Random rand, int jumlah) {
        for (int i = 0; i < jumlah; i++) {
            int randomIndex = rand.nextInt(i + 1); // between 0 and i inclusive
            list.insertAt(randomIndex, i); // Insert at random index
        }
        return list;
    }

    public static void dupes(linkedlist list, Random rand, int jumlah){
        for (int i = 0; i < jumlah; i++) {
            list.insert(rand.nextInt(jumlah - 1)); // Reduced range for better visualization
        }
    }

    // Helper method to copy a linkedlist
    public static linkedlist copyLinkedList(linkedlist original) {
        linkedlist copy = new linkedlist();
        node temp = original.first;
        while (temp != null) {
            copy.insert(temp.getdata());
            temp = temp.getnext();
        }
        return copy;
    }
}