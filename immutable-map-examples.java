import java.util.HashMap;
import java.util.Map;

// Immutable Maps (Java 9+): Map.of(), Map.ofEntries(), and Map.copyOf()

class ImmutableMapExamples {
    public static void main(String[] args) {
        // Map.of works for up to 10 key-value pairs (no null keys or values)
        Map<String, Integer> marks = Map.of(
                "Rahul", 88,
                "Ananya", 94,
                "Kiran", 81
        );
        System.out.println("Marks map: " + marks);
        System.out.println("Ananya score: " + marks.get("Ananya"));

        // Modifying Map.of throws UnsupportedOperationException
        try {
            marks.put("Vikram", 90);
        } catch (UnsupportedOperationException e) {
            System.out.println("Cannot add to Map.of() - it is immutable");
        }

        // Map.ofEntries works for any number of entries
        Map<String, String> countryCodes = Map.ofEntries(
                Map.entry("IN", "India"),
                Map.entry("US", "United States"),
                Map.entry("JP", "Japan"),
                Map.entry("UK", "United Kingdom")
        );
        System.out.println("Country codes: " + countryCodes);

        // Map.copyOf freezes an existing HashMap into an unmodifiable map
        Map<Integer, String> temp = new HashMap<>();
        temp.put(1, "Admin");
        temp.put(2, "User");
        Map<Integer, String> fixedRoles = Map.copyOf(temp);
        temp.put(3, "Guest"); // does not change fixedRoles

        System.out.println("Mutable map: " + temp);
        System.out.println("Immutable copy: " + fixedRoles);
    }
}
