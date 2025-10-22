package arraylist;
import java.util.*;

import java.util.*;

public class ArrayListTasks {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(1, 5, 58, 0, 58, 75));

        ArrayList<Integer> copy = new ArrayList<>(numbers);

        Collections.reverse(numbers);

        Collections.swap(numbers,0,2);

        for (int num:numbers){
            System.out.println(num);
        }

        Collections.sort(numbers);

        ArrayList<Integer> noDuplicates = new ArrayList<>(new LinkedHashSet<>(numbers));

        ArrayList<Integer> list2 = new ArrayList<>(Arrays.asList(58, 10, 75));
        list2.retainAll(numbers);
        System.out.println("Common: " + list2);

        int largest = Collections.max(numbers);

        ArrayList<Integer> combined = new ArrayList<>(numbers);
        combined.addAll(Arrays.asList(100, 200, 300));

        TreeSet<Integer> sortedUnique = new TreeSet<>(numbers);
        sortedUnique.remove(sortedUnique.last());
        int secondLargest = sortedUnique.last();

        System.out.println("Copy: " + copy);
        System.out.println("Reversed: " + numbers);
        System.out.println("No duplicates: " + noDuplicates);
        System.out.println("Largest: " + largest);
        System.out.println("Combined: " + combined);
        System.out.println("Second largest: " + secondLargest);
    }
}
