import java.util.*;

// Collections Framework: List, Set, Map, Queue, Comparable, Comparator, iteration

class CollectionsFramework {

    // Comparable gives natural sorting order inside the class
    static class Product implements Comparable<Product> {
        int id;
        String name;
        double price;

        Product(int id, String name, double price) {
            this.id = id;
            this.name = name;
            this.price = price;
        }

        @Override
        public int compareTo(Product other) {
            return Integer.compare(this.id, other.id);
        }

        @Override
        public String toString() {
            return id + "-" + name + " ($" + price + ")";
        }
    }

    public static void main(String[] args) {
        // ArrayList (fast index lookup) vs LinkedList (fast add/remove at start/end)
        List<String> arrayList = new ArrayList<>(Arrays.asList("Java", "Spring", "SQL"));
        LinkedList<String> linkedList = new LinkedList<>(arrayList);
        linkedList.addFirst("HTML");
        System.out.println("ArrayList: " + arrayList);
        System.out.println("LinkedList: " + linkedList);

        // HashSet (no duplicates, random order) vs TreeSet (no duplicates, sorted)
        Set<String> hashSet = new HashSet<>(Arrays.asList("Mango", "Apple", "Banana", "Apple"));
        Set<String> treeSet = new TreeSet<>(hashSet);
        System.out.println("HashSet: " + hashSet);
        System.out.println("TreeSet: " + treeSet);

        // HashMap (fast lookup, unsorted) vs TreeMap (sorted by keys)
        Map<String, Integer> hashMap = new HashMap<>();
        hashMap.put("Rahul", 85);
        hashMap.put("Amit", 92);
        Map<String, Integer> treeMap = new TreeMap<>(hashMap);
        System.out.println("HashMap: " + hashMap);
        System.out.println("TreeMap: " + treeMap);

        // PriorityQueue (processes smallest/highest priority first)
        Queue<Integer> pq = new PriorityQueue<>(Arrays.asList(30, 10, 20));
        System.out.print("PriorityQueue order: ");
        while (!pq.isEmpty()) {
            System.out.print(pq.poll() + " ");
        }
        System.out.println();

        // Sorting with Comparable and Comparator
        List<Product> items = new ArrayList<>(Arrays.asList(
                new Product(3, "Mouse", 25),
                new Product(1, "Laptop", 900),
                new Product(2, "Keyboard", 60)
        ));
        Collections.sort(items); // sorts by id (Comparable)
        System.out.println("Sorted by ID: " + items);

        items.sort((a, b) -> Double.compare(a.price, b.price)); // sorts by price (Comparator)
        System.out.println("Sorted by Price: " + items);

        // Safe removal while iterating using Iterator
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            if (it.next().equals("SQL")) {
                it.remove();
            }
        }
        System.out.println("After removing SQL: " + arrayList);
    }
}
