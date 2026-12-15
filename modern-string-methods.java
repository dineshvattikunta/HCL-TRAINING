import java.util.List;
import java.util.stream.Collectors;

// Modern String Methods (Java 11 to 15): isBlank, strip, lines, repeat, indent, formatted

class ModernStringMethods {
    public static void main(String[] args) {
        // isBlank() checks if string is empty or only whitespace (Java 11)
        String emptyText = "   \t  ";
        System.out.println("isEmpty(): " + emptyText.isEmpty());
        System.out.println("isBlank(): " + emptyText.isBlank());

        // strip(), stripLeading(), stripTrailing() remove Unicode whitespace cleanly (Java 11)
        String raw = "   Java Full Stack   ";
        System.out.println("strip(): [" + raw.strip() + "]");
        System.out.println("stripLeading(): [" + raw.stripLeading() + "]");
        System.out.println("stripTrailing(): [" + raw.stripTrailing() + "]");

        // repeat() repeats a string n times (Java 11)
        System.out.println("repeat(3): " + "Go! ".repeat(3));

        // lines() splits multi-line text into a Stream of lines (Java 11)
        String multiLine = "Core Java\nGit\nSQL";
        List<String> lines = multiLine.lines().collect(Collectors.toList());
        System.out.println("lines(): " + lines);

        // indent(n) adds spaces to each line (Java 12)
        System.out.print("indent(4):\n" + "Line 1\nLine 2".indent(4));

        // formatted() formats placeholders directly on the string (Java 15)
        String msg = "User %s scored %d%%".formatted("Dinesh", 95);
        System.out.println("formatted(): " + msg);
    }
}
