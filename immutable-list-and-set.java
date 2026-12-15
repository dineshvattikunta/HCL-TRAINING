import java.util.ArrayList;
import java.util.List;
import java.util.Set;

// Immutable List & Set (Java 9+): List.of(), Set.of(), and copyOf()

class ImmutableListAndSet {
    public static void main(String[] args) {
        // List.of creates a fixed, unmodifiable list (does not allow null values)
        List<String> languages = List.of("Java", "SQL", "Git");
        System.out.println("Immutable List: " + languages);
        System.out.println("First item: " + languages.get(0));

        // Trying to add or change throws UnsupportedOperationException
        try {
            languages.add("Python");
        } catch (UnsupportedOperationException e) {
            System.out.println("Cannot modify List.of() - it is immutable");
        }

        // Set.of creates an unmodifiable set (duplicate values are not allowed)
        Set<Integer> codes = Set.of(101, 102, 103);
        System.out.println("Immutable Set: " + codes);
        System.out.println("Contains 102: " + codes.contains(102));

        // List.copyOf creates an unmodifiable copy from an existing mutable list
        List<String> mutable = new ArrayList<>();
        mutable.add("Spring");
        mutable.add("Docker");
        List<String> lockedCopy = List.copyOf(mutable);
        mutable.add("React"); // does not affect lockedCopy

        System.out.println("Original mutable list: " + mutable);
        System.out.println("Locked copy: " + lockedCopy);
    }
}
