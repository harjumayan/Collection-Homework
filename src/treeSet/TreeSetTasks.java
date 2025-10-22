package treeSet;

import java.util.*;

public class TreeSetTasks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();
        TreeSet<String> words = new TreeSet<>(Arrays.asList(sentence.split(" ")));
        System.out.println("Sorted unique words: " + words);

        // Auto-remove duplicates + sort
        int[] nums = {7, 3, 9, 1, 3, 7, 5};
        TreeSet<Integer> sorted = new TreeSet<>();
        for (int n : nums) sorted.add(n);
        System.out.println("Sorted: " + sorted);

        // Range query
        TreeSet<Integer> numbers = new TreeSet<>();
        for (int i = 1; i <= 100; i++) numbers.add(i);
        System.out.println("Range 25–50: " + numbers.subSet(25, 51));

        // Explanation
        System.out.println("TreeSet keeps elements sorted automatically (using Red-Black Tree) and supports fast range queries.");
    }
}
