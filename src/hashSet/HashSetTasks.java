package hashSet;

import java.util.*;

public class HashSetTasks {
    public static void main(String[] args) {
        // Remove duplicates
        int[] arr = {3, 5, 2, 3, 7, 5, 2};
        HashSet<Integer> set = new HashSet<>();
        for (int n : arr) set.add(n);
        System.out.println("Unique: " + set);

        // Common elements
        HashSet<Integer> s1 = new HashSet<>(Arrays.asList(1, 2, 3, 4));
        HashSet<Integer> s2 = new HashSet<>(Arrays.asList(3, 4, 5, 6));
        s1.retainAll(s2);
        System.out.println("Common: " + s1);
    }
}
