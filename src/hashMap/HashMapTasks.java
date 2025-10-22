package hashMap;
import java.util.*;

public class HashMapTasks {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("A", 10);
        map.put("B", 20);
        map.put("C", 30);

        ArrayList<Integer> valuesList = new ArrayList<>(map.values());
        System.out.println("Values list: " + valuesList);

        String sentence = "hello world hello java world";
        HashMap<String, Integer> countMap = new HashMap<>();
        for (String word : sentence.split(" ")) {
            countMap.put(word, countMap.getOrDefault(word, 0) + 1);
        }
        System.out.println("Word count: " + countMap);

        HashMap<String, String> phoneBook = new HashMap<>();
        phoneBook.put("Alice", "555-1234");
        phoneBook.put("Bob", "555-5678");

        String input = "aabbcdde";
        LinkedHashMap<Character, Integer> charCount = new LinkedHashMap<>();
        for (char c : input.toCharArray())
            charCount.put(c, charCount.getOrDefault(c, 0) + 1);
        for (var e : charCount.entrySet()) {
            if (e.getValue() == 1) {
                System.out.println("First non-repeating: " + e.getKey());
                break;
            }
        }
    }
}

