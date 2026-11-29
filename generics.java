import java.util.Arrays;
import java.util.List;

// Generics & Try-With-Resources: generic class, bounded types, wildcards, AutoCloseable

class GenericsDemo {

    // Simple generic class
    static class Box<T> {
        private T value;
        public void set(T value) { this.value = value; }
        public T get() { return value; }
    }

    // Bounded type: only accepts Number or its subclasses (Integer, Double, etc.)
    static class MathBox<T extends Number> {
        private T num;
        MathBox(T num) { this.num = num; }
        double doubleValue() { return num.doubleValue() * 2; }
    }

    // Generic method
    static <E> void printArray(E[] arr) {
        for (E item : arr) {
            System.out.print(item + " ");
        }
        System.out.println();
    }

    // Wildcard (? extends Number) accepts List<Integer>, List<Double>, etc.
    static double sumNumbers(List<? extends Number> list) {
        double sum = 0;
        for (Number n : list) {
            sum += n.doubleValue();
        }
        return sum;
    }

    // Custom resource for try-with-resources
    static class MyConnection implements AutoCloseable {
        public void runQuery() {
            System.out.println("Running database query...");
        }

        @Override
        public void close() {
            System.out.println("Connection closed automatically.");
        }
    }

    public static void main(String[] args) {
        Box<String> nameBox = new Box<>();
        nameBox.set("Java Generics");
        System.out.println("Box value: " + nameBox.get());

        MathBox<Integer> mBox = new MathBox<>(15);
        System.out.println("Doubled: " + mBox.doubleValue());

        System.out.print("Generic method: ");
        printArray(new Integer[]{1, 2, 3});

        System.out.println("Sum of ints: " + sumNumbers(Arrays.asList(10, 20, 30)));
        System.out.println("Sum of doubles: " + sumNumbers(Arrays.asList(1.5, 2.5)));

        // try-with-resources closes MyConnection automatically when try ends
        try (MyConnection conn = new MyConnection()) {
            conn.runQuery();
        }
    }
}
