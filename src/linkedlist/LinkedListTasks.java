package linkedlist;

import java.util.*;


public class LinkedListTasks {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>(Arrays.asList("a", "b", "c", "b", "a"));

        Collections.reverse(list);

        int mid = list.size()/2;
        System.out.println(list.get(mid));

        LinkedList<String> original = new LinkedList<>(list);
        LinkedList<String> reversed = new LinkedList<>(list);
        Collections.reverse(reversed);
        System.out.println(original.equals(reversed));

        LinkedList<String> noDup = new LinkedList<>(new LinkedHashSet<>(list));
        System.out.println(noDup);
    }
}
