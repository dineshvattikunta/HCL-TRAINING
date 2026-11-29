import java.util.ArrayList;
import java.util.List;

// Memory Management: stack vs heap, garbage collection, memory pitfalls

class MemoryManagement {

    static class DataItem {
        byte[] data = new byte[1024 * 100]; // 100 KB
        String name;

        DataItem(String name) {
            this.name = name;
        }
    }

    // Method variables like 'a', 'b', 'sum' stay in Stack memory
    static int add(int a, int b) {
        int sum = a + b;
        return sum;
    }

    public static void main(String[] args) {
        // Stack stores local primitives and object references
        int total = add(10, 20);
        // Objects created with 'new' live in Heap memory
        DataItem item = new DataItem("Sample");
        System.out.println("Stack sum: " + total + ", Heap object: " + item.name);

        // Checking heap free memory and Garbage Collection (GC)
        Runtime rt = Runtime.getRuntime();
        System.out.println("Free memory before allocation (KB): " + (rt.freeMemory() / 1024));

        List<DataItem> list = new ArrayList<>();
        for (int i = 0; i < 20; i++) {
            list.add(new DataItem("Item-" + i));
        }
        System.out.println("Free memory after allocation (KB): " + (rt.freeMemory() / 1024));

        // Removing references makes objects eligible for Garbage Collection
        list.clear();
        list = null;
        item = null;
        System.gc(); // requests JVM to run garbage collector
        System.out.println("Free memory after GC request (KB): " + (rt.freeMemory() / 1024));

        // Pitfall fix: use StringBuilder instead of '+' inside loops to save memory
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= 5; i++) {
            sb.append("Word").append(i).append(" ");
        }
        System.out.println("Built using StringBuilder: " + sb.toString().trim());
    }
}
