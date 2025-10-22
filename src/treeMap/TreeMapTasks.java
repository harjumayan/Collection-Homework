package treeMap;

import java.util.*;

public class TreeMapTasks {
    public static void main(String[] args) {
        // Student grades
        TreeMap<String, Double> grades = new TreeMap<>();
        grades.put("Anna", 85.5);
        grades.put("Ben", 91.0);
        grades.put("Clara", 77.3);
        grades.put("David", 88.8);
        grades.put("Ella", 92.5);

        System.out.println("Students (A–Z): " + grades);
        double max = Collections.max(grades.values());
        for (var e : grades.entrySet())
            if (e.getValue() == max)
                System.out.println("Highest grade: " + e.getKey() + " -> " + e.getValue());

        // Countries and capitals
        TreeMap<String, String> countries = new TreeMap<>();
        countries.put("Armenia", "Yerevan");
        countries.put("France", "Paris");
        countries.put("Italy", "Rome");
        countries.put("Germany", "Berlin");
        countries.put("Japan", "Tokyo");
        countries.put("USA", "Washington");
        countries.put("Canada", "Ottawa");
        countries.put("Spain", "Madrid");

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter country: ");
        String country = sc.nextLine();
        System.out.println("Capital: " + countries.getOrDefault(country, "Not found"));
        System.out.println("All countries: " + countries);

        // Products and prices
        TreeMap<String, Integer> products = new TreeMap<>();
        products.put("Laptop", 1000);
        products.put("Phone", 800);
        products.put("Tablet", 600);
        products.put("Mouse", 50);
        products.put("Keyboard", 100);
        products.put("Monitor", 300);

        for (String key : products.keySet())
            products.put(key, (int) (products.get(key) * 1.10));
        System.out.println("Updated prices: " + products);
    }
}
